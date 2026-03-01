package com.stravacoach.domain.model

data class CoachFeedback(
    val summary: String,
    val paceAnalysis: String,
    val heartRateAnalysis: String,
    val suggestions: List<String>,
    val trainingLoad: TrainingLoad,
    val recoveryRecommendation: RecoveryRecommendation
)

enum class TrainingLoad {
    LIGHT, MODERATE, HARD, VERY_HARD
}

enum class RecoveryRecommendation {
    REST_DAY, LIGHT_ACTIVITY, NORMAL_TRAINING, PUSH_IT
}
