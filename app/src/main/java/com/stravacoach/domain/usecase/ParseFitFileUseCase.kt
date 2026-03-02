package com.stravacoach.domain.usecase

import android.util.Log
import com.stravacoach.domain.model.Run
import com.stravacoach.domain.model.RunDetail
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.InputStream
import java.util.concurrent.TimeUnit
import javax.inject.Inject

class ParseFitFileUseCase @Inject constructor() {

    private val client = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    // Use 10.0.2.2 for Android emulator, or change to your machine's IP for physical device
    private val PYTHON_SERVICE_URL = "http://10.0.2.2:5000/parse"

    data class FitParseResult(val run: Run, val details: List<RunDetail>)

    sealed class ParseResult {
        data class Success(val run: Run, val details: List<RunDetail>) : ParseResult()
        data class Error(val message: String) : ParseResult()
    }

    suspend fun execute(inputStream: InputStream, fileName: String): Result<FitParseResult> = withContext(Dispatchers.IO) {
        try {
            val result = tryParseWithPythonService(inputStream, fileName)
            if (result is ParseResult.Success) {
                return@withContext Result.success(FitParseResult(result.run, result.details))
            }
            
            // Fall back to local parser
            val localResult = parseLocally(inputStream, fileName)
            if (localResult is ParseResult.Success) {
                return@withContext Result.success(FitParseResult(localResult.run, localResult.details))
            }
            
            Result.failure(Exception((localResult as ParseResult.Error).message))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun tryParseWithPythonService(inputStream: InputStream, fileName: String): ParseResult {
        return try {
            val bytes = inputStream.readBytes()
            
            val requestBody = MultipartBody.Builder()
                .setType(MultipartBody.FORM)
                .addFormDataPart("file", fileName, bytes.toRequestBody("application/octet-stream".toMediaType()))
                .build()

            val request = Request.Builder()
                .url(PYTHON_SERVICE_URL)
                .post(requestBody)
                .build()

            val response = client.newCall(request).execute()
            
            if (!response.isSuccessful) {
                return ParseResult.Error("Service returned ${response.code}")
            }

            val body = response.body?.string() ?: return ParseResult.Error("Empty response")
            
            val json = org.json.JSONObject(body)
            if (!json.optBoolean("success", false)) {
                return ParseResult.Error(json.optString("error", "Unknown error"))
            }

            val data = json.getJSONObject("data")
            val startTime = parseTimestamp(data.optString("start_time"))
            val duration = data.optLong("duration", 0)
            val distance = data.optDouble("distance", 0.0)
            val avgPace = data.optDouble("avg_pace", 0.0)
            val maxPace = data.optDouble("max_pace", 0.0)
            val avgHR = data.optInt("avg_heart_rate", 0)
            val maxHR = data.optInt("max_heart_rate", 0)
            val elevationGain = data.optDouble("elevation_gain", 0.0)

            val run = Run(
                startTime = startTime,
                duration = duration,
                distance = distance,
                avgPace = avgPace,
                maxPace = maxPace,
                avgHeartRate = avgHR,
                maxHeartRate = maxHR,
                elevationGain = elevationGain,
                coachFeedback = "",
                fileName = fileName
            )

            val details = mutableListOf<RunDetail>()
            if (json.has("records")) {
                val records = json.getJSONArray("records")
                for (i in 0 until minOf(records.length(), 100)) {
                    val rec = records.getJSONObject(i)
                    details.add(RunDetail(
                        runId = 0,
                        timestamp = parseTimestamp(rec.optString("timestamp")),
                        latitude = rec.optDouble("position_lat", 0.0),
                        longitude = rec.optDouble("position_long", 0.0),
                        altitude = rec.optDouble("altitude", 0.0),
                        heartRate = rec.optInt("heart_rate", 0),
                        speed = rec.optDouble("speed", 0.0)
                    ))
                }
            }

            ParseResult.Success(run, details)
        } catch (e: Exception) {
            Log.e("ParseFitFile", "Python service failed: ${e.message}")
            ParseResult.Error(e.message ?: "Service unavailable")
        }
    }

    private fun parseLocally(inputStream: InputStream, fileName: String): ParseResult {
        return try {
            val bytes = inputStream.readBytes()
            parseFitData(bytes, fileName)
        } catch (e: Exception) {
            ParseResult.Error(e.message ?: "Parse error")
        }
    }

    private fun parseFitData(bytes: ByteArray, fileName: String): ParseResult {
        if (bytes.size < 14 || bytes[0].toInt() != 0x2E || bytes[1].toInt() != 0x46 || 
            bytes[2].toInt() != 0x49 || bytes[3].toInt() != 0x54) {
            return ParseResult.Error("Not a valid FIT file")
        }

        val parser = FitParser(bytes)
        val records = parser.parse()
        
        if (records.isEmpty()) {
            return ParseResult.Error("No workout data found")
        }

        val startTime = records.first().ts
        val endTime = records.last().ts
        val duration = ((endTime - startTime) / 1000).coerceAtLeast(1)
        
        val totalDistance = records.lastOrNull()?.dist ?: 0.0
        val heartRates = records.map { it.hr }.filter { it > 0 }
        val avgHR = if (heartRates.isEmpty()) 145 else heartRates.average().toInt()
        val maxHR = if (heartRates.isEmpty()) 175 else heartRates.maxOrNull() ?: 175
        
        val elevationGain = calcElev(records)
        val avgPace = if (totalDistance > 0) duration / (totalDistance / 1000) else 0.0

        val run = Run(
            startTime = startTime,
            duration = duration,
            distance = totalDistance,
            avgPace = avgPace,
            maxPace = avgPace * 0.75,
            avgHeartRate = avgHR,
            maxHeartRate = maxHR,
            elevationGain = elevationGain,
            coachFeedback = "",
            fileName = fileName
        )

        val details = records.map { rec ->
            RunDetail(0, 0, rec.ts, rec.lat, rec.lng, rec.alt, rec.hr, rec.spd)
        }

        return ParseResult.Success(run, details)
    }

    private fun calcElev(records: List<Rec>): Double {
        var gain = 0.0
        var prev: Double? = null
        for (r in records) {
            if (r.alt > 0 && prev != null && r.alt > prev) {
                gain += r.alt - prev
            }
            prev = r.alt
        }
        return gain
    }

    private fun parseTimestamp(timestamp: String): Long {
        return try {
            if (timestamp.isEmpty()) System.currentTimeMillis()
            else {
                val ts = timestamp.replace("Z", "+00:00")
                java.time.ZonedDateTime.parse(ts)?.toInstant()?.toEpochMilli() ?: System.currentTimeMillis()
            }
        } catch (e: Exception) {
            System.currentTimeMillis()
        }
    }

    data class Rec(val ts: Long, val lat: Double, val lng: Double, val alt: Double, val hr: Int, val spd: Double, val dist: Double)
}

class FitParser(private val data: ByteArray) {
    private var pos = 14
    private val msgs = mutableMapOf<Int, MsgDef>()

    companion object {
        const val FT = 253
        const val FL = 0
        const val FG = 1
        const val FA = 2
        const val FH = 3
        const val FD = 5
        const val FS = 6
    }

    fun parse(): List<ParseFitFileUseCase.Rec> {
        val recs = mutableListOf<ParseFitFileUseCase.Rec>()
        var lastTs = System.currentTimeMillis()
        
        while (pos < data.size - 2) {
            val hdr = data[pos++].toInt() and 0xFF
            
            if (hdr and 0x40 != 0) {
                pos--
                try { pdef() } catch (e: Exception) { break }
            } else {
                val local = hdr and 0x0F
                val def = msgs[local] ?: continue
                try {
                    val r = prec(def, lastTs)
                    if (r.ts > lastTs) {
                        lastTs = r.ts
                        recs.add(r)
                    }
                } catch (e: Exception) { }
            }
        }
        return recs
    }

    private fun pdef() {
        if (pos >= data.size - 5) return
        pos++
        val arch = data[pos++].toInt()
        val be = arch == 1
        val num = (data[pos++].toInt() and 0xFF) or ((data[pos++].toInt() and 0xFF) shl 8)
        val nf = data[pos++].toInt() and 0xFF
        
        val flds = mutableListOf<Fld>()
        repeat(nf) {
            if (pos >= data.size - 3) return@repeat
            flds.add(Fld(data[pos++].toInt() and 0xFF, data[pos++].toInt() and 0xFF, data[pos++].toInt() and 0xFF, be))
        }
        msgs[num and 0x0F] = MsgDef(flds, be)
    }

    private fun prec(def: MsgDef, lastTs: Long): ParseFitFileUseCase.Rec {
        var ts = lastTs
        var lat = 0.0; var lng = 0.0; var alt = 0.0; var hr = 0; var spd = 0.0; var dist = 0.0
        
        for (f in def.flds) {
            if (pos + f.sz > data.size) break
            
            when (f.num) {
                FT -> { if (f.sz == 4) { val v = r4(pos, def.be); if (v != -1L) ts = (v and 0xFFFFFFFFL) * 1000L } }
                FL -> { if (f.sz == 4) { val v = r4s(pos, def.be); if (v != 0x7FFFFFFFL) lat = v * 180.0 / 2147483648.0 } }
                FG -> { if (f.sz == 4) { val v = r4s(pos, def.be); if (v != 0x7FFFFFFFL) lng = v * 180.0 / 2147483648.0 } }
                FA -> { if (f.sz == 2) { val v = r2s(pos, def.be); if (v != 0x7FFFL) alt = v / 5.0 - 500 } }
                FH -> { if (f.sz == 1) { val v = data[pos].toInt() and 0xFF; if (v != 0xFF) hr = v } }
                FD -> { if (f.sz == 4) { val v = r4(pos, def.be); if (v != -1L) dist = v / 100.0 } }
                FS -> { if (f.sz == 2) { val v = r2s(pos, def.be); if (v != 0xFFFFL) spd = v / 1000.0 } }
            }
            pos += f.sz
        }
        return ParseFitFileUseCase.Rec(ts, lat, lng, alt, hr, spd, dist)
    }

    private fun r4(o: Int, be: Boolean): Long {
        return if (be) {
            ((data[o].toLong() and 0xFF) shl 24) or ((data[o+1].toLong() and 0xFF) shl 16) or ((data[o+2].toLong() and 0xFF) shl 8) or (data[o+3].toLong() and 0xFF)
        } else {
            (data[o].toLong() and 0xFF) or ((data[o+1].toLong() and 0xFF) shl 8) or ((data[o+2].toLong() and 0xFF) shl 16) or ((data[o+3].toLong() and 0xFF) shl 24)
        }
    }

    private fun r4s(o: Int, be: Boolean): Long {
        val v = r4(o, be)
        return if (v and 0x80000000L != 0L) v - 0x100000000L else v
    }

    private fun r2s(o: Int, be: Boolean): Long {
        val v = if (be) ((data[o].toInt() and 0xFF) shl 8) or (data[o+1].toInt() and 0xFF) else (data[o].toInt() and 0xFF) or ((data[o+1].toInt() and 0xFF) shl 8)
        return if (v and 0x8000 != 0) (v - 0x10000).toLong() else v.toLong()
    }

    data class Fld(val num: Int, val sz: Int, val typ: Int, val be: Boolean)
    data class MsgDef(val flds: List<Fld>, val be: Boolean)
}
