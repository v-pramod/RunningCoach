package com.stravacoach.domain.model

data class Run(
    val id: Long = 0,
    val startTime: Long,
    val duration: Long, // seconds
    val distance: Double, // meters
    val avgPace: Double, // seconds per km
    val maxPace: Double,
    val avgHeartRate: Int,
    val maxHeartRate: Int,
    val elevationGain: Double, // meters
    val coachFeedback: String,
    val fileName: String
)
