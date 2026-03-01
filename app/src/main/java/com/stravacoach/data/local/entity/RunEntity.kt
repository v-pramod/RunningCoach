package com.stravacoach.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.stravacoach.domain.model.Run

@Entity(tableName = "runs")
data class RunEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val startTime: Long,
    val duration: Long,
    val distance: Double,
    val avgPace: Double,
    val maxPace: Double,
    val avgHeartRate: Int,
    val maxHeartRate: Int,
    val elevationGain: Double,
    val coachFeedback: String,
    val fileName: String
) {
    fun toDomain(): Run = Run(
        id = id,
        startTime = startTime,
        duration = duration,
        distance = distance,
        avgPace = avgPace,
        maxPace = maxPace,
        avgHeartRate = avgHeartRate,
        maxHeartRate = maxHeartRate,
        elevationGain = elevationGain,
        coachFeedback = coachFeedback,
        fileName = fileName
    )

    companion object {
        fun fromDomain(run: Run): RunEntity = RunEntity(
            id = run.id,
            startTime = run.startTime,
            duration = run.duration,
            distance = run.distance,
            avgPace = run.avgPace,
            maxPace = run.maxPace,
            avgHeartRate = run.avgHeartRate,
            maxHeartRate = run.maxHeartRate,
            elevationGain = run.elevationGain,
            coachFeedback = run.coachFeedback,
            fileName = run.fileName
        )
    }
}
