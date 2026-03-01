package com.stravacoach.domain.model

data class RunDetail(
    val id: Long = 0,
    val runId: Long,
    val timestamp: Long,
    val latitude: Double,
    val longitude: Double,
    val altitude: Double,
    val heartRate: Int,
    val speed: Double // m/s
)
