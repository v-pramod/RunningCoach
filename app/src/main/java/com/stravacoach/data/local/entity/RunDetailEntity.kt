package com.stravacoach.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.stravacoach.domain.model.RunDetail

@Entity(
    tableName = "run_details",
    foreignKeys = [
        ForeignKey(
            entity = RunEntity::class,
            parentColumns = ["id"],
            childColumns = ["runId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("runId")]
)
data class RunDetailEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val runId: Long,
    val timestamp: Long,
    val latitude: Double,
    val longitude: Double,
    val altitude: Double,
    val heartRate: Int,
    val speed: Double
) {
    fun toDomain(): RunDetail = RunDetail(
        id = id,
        runId = runId,
        timestamp = timestamp,
        latitude = latitude,
        longitude = longitude,
        altitude = altitude,
        heartRate = heartRate,
        speed = speed
    )

    companion object {
        fun fromDomain(detail: RunDetail): RunDetailEntity = RunDetailEntity(
            id = detail.id,
            runId = detail.runId,
            timestamp = detail.timestamp,
            latitude = detail.latitude,
            longitude = detail.longitude,
            altitude = detail.altitude,
            heartRate = detail.heartRate,
            speed = detail.speed
        )
    }
}
