package com.stravacoach.domain.usecase

import com.stravacoach.domain.model.CoachFeedback
import com.stravacoach.domain.model.RecoveryRecommendation
import com.stravacoach.domain.model.Run
import com.stravacoach.domain.model.TrainingLoad
import javax.inject.Inject
import kotlin.math.roundToInt

class AnalyzeRunUseCase @Inject constructor() {

    fun execute(run: Run, previousRuns: List<Run> = emptyList()): CoachFeedback {
        // Analyze pace consistency
        val paceAnalysis = analyzePace(run)
        
        // Analyze heart rate
        val hrAnalysis = analyzeHeartRate(run)
        
        // Determine training load
        val trainingLoad = calculateTrainingLoad(run)
        
        // Get recovery recommendation
        val recovery = calculateRecovery(run, previousRuns)
        
        // Generate suggestions
        val suggestions = generateSuggestions(run, paceAnalysis, hrAnalysis, trainingLoad)
        
        // Create summary
        val summary = generateSummary(run, trainingLoad, recovery)
        
        return CoachFeedback(
            summary = summary,
            paceAnalysis = paceAnalysis,
            heartRateAnalysis = hrAnalysis,
            suggestions = suggestions,
            trainingLoad = trainingLoad,
            recoveryRecommendation = recovery
        )
    }

    private fun analyzePace(run: Run): String {
        // Calculate pace variability (simplified)
        val paceVariability = ((run.maxPace - run.avgPace) / run.avgPace * 100).roundToInt()
        
        return when {
            paceVariability < 10 -> "Excellent pace consistency! You maintained a steady rhythm throughout your run."
            paceVariability < 20 -> "Good pace management. Try to avoid significant speed variations in future runs."
            else -> "Your pace varied significantly. Consider using negative splits or steady-state running to improve consistency."
        }
    }

    private fun analyzeHeartRate(run: Run): String {
        // Estimate HR zones based on max HR (assume max HR = 220 - age, default 30 years = 190)
        val assumedMaxHR = 190
        val hrZones = calculateHeartRateZones(run.avgHeartRate, assumedMaxHR)
        
        val zone1Pct = hrZones[0]
        val zone2Pct = hrZones[1]
        val zone3Pct = hrZones[2]
        val zone4Pct = hrZones[3]
        val zone5Pct = hrZones[4]
        
        return buildString {
            append("Heart Rate Analysis (Avg: ${run.avgHeartRate} bpm, Max: ${run.maxHeartRate} bpm):\n")
            append("- Zone 1 (Recovery): ${zone1Pct}%\n")
            append("- Zone 2 (Aerobic): ${zone2Pct}%\n")
            append("- Zone 3 (Tempo): ${zone3Pct}%\n")
            append("- Zone 4 (Threshold): ${zone4Pct}%\n")
            append("- Zone 5 (Max): ${zone5Pct}%\n")
            
            when {
                zone1Pct + zone2Pct > 70 -> "Great base building! Most of your time was in the aerobic zone."
                zone4Pct + zone5Pct > 30 -> "High intensity session. Ensure adequate recovery after this workout."
                else -> "Well-balanced training distribution across zones."
            }
        }
    }

    private fun calculateHeartRateZones(avgHR: Int, maxHR: Int): List<Int> {
        // Simplified zone calculation
        val zone1Max = (maxHR * 0.6).toInt()
        val zone2Max = (maxHR * 0.7).toInt()
        val zone3Max = (maxHR * 0.8).toInt()
        val zone4Max = (maxHR * 0.9).toInt()
        
        // Estimate distribution based on average HR
        val zone1 = ((zone1Max.toDouble() / avgHR) * 20).toInt().coerceIn(0, 40)
        val zone2 = ((zone2Max.toDouble() / avgHR) * 25).toInt().coerceIn(10, 50)
        val zone3 = ((zone3Max.toDouble() / avgHR) * 25).toInt().coerceIn(5, 40)
        val zone4 = ((zone4Max.toDouble() / avgHR) * 20).toInt().coerceIn(0, 30)
        val zone5 = 100 - zone1 - zone2 - zone3 - zone4
        
        return listOf(zone1.coerceAtLeast(5), zone2.coerceAtLeast(10), zone3, zone4, zone5.coerceAtLeast(0))
    }

    private fun calculateTrainingLoad(run: Run): TrainingLoad {
        // Simple training load calculation based on duration and intensity
        val durationMinutes = run.duration / 60.0
        val intensity = run.avgHeartRate / 190.0 // Normalized intensity
        
        val load = durationMinutes * intensity
        
        return when {
            load < 50 -> TrainingLoad.LIGHT
            load < 100 -> TrainingLoad.MODERATE
            load < 150 -> TrainingLoad.HARD
            else -> TrainingLoad.VERY_HARD
        }
    }

    private fun calculateRecovery(run: Run, previousRuns: List<Run>): RecoveryRecommendation {
        if (previousRuns.isEmpty()) {
            return RecoveryRecommendation.NORMAL_TRAINING
        }
        
        // Check recent hard sessions (last 3 days)
        val recentRuns = previousRuns.take(3)
        val hardSessions = recentRuns.count { 
            calculateTrainingLoad(it) == TrainingLoad.HARD || 
            calculateTrainingLoad(it) == TrainingLoad.VERY_HARD 
        }
        
        val lastRunLoad = calculateTrainingLoad(run)
        
        return when {
            hardSessions >= 3 || lastRunLoad == TrainingLoad.VERY_HARD -> RecoveryRecommendation.REST_DAY
            hardSessions >= 2 || lastRunLoad == TrainingLoad.HARD -> RecoveryRecommendation.LIGHT_ACTIVITY
            else -> RecoveryRecommendation.NORMAL_TRAINING
        }
    }

    private fun generateSuggestions(
        run: Run, 
        paceAnalysis: String, 
        hrAnalysis: String,
        trainingLoad: TrainingLoad
    ): List<String> {
        val suggestions = mutableListOf<String>()
        
        // Pace suggestions
        if (run.distance > 10000) {
            suggestions.add("Consider adding pace intervals in your next training session to improve speed.")
        }
        
        // HR suggestions
        if (run.avgHeartRate > 170) {
            suggestions.add("Your average heart rate was high. Include more easy runs to build your aerobic base.")
        }
        
        // Distance-based suggestions
        when {
            run.distance < 5000 -> suggestions.add("Great short run! Try to gradually increase distance over several weeks.")
            run.distance in 5000.0..10000.0 -> suggestions.add("Solid medium-distance run. Work on maintaining consistent pace.")
            run.distance in 10000.0..21000.0 -> suggestions.add("Impressive long run! Ensure proper recovery and nutrition.")
            else -> suggestions.add("Ultra distance! Make sure you're fueling properly and listening to your body.")
        }
        
        // Elevation suggestions
        if (run.elevationGain > 100) {
            suggestions.add("Good elevation training! Include hill repeats to improve climbing strength.")
        }
        
        // Training load suggestions
        when (trainingLoad) {
            TrainingLoad.LIGHT -> suggestions.add("Light session - good for active recovery days.")
            TrainingLoad.MODERATE -> suggestions.add("Moderate load - maintain this balance for steady improvement.")
            TrainingLoad.HARD -> suggestions.add("Hard session - schedule an easy day tomorrow.")
            TrainingLoad.VERY_HARD -> suggestions.add("Very hard session - consider a rest day or active recovery.")
        }
        
        return suggestions
    }

    private fun generateSummary(run: Run, trainingLoad: TrainingLoad, recovery: RecoveryRecommendation): String {
        val distanceKm = run.distance / 1000
        val durationMin = run.duration / 60
        val paceMin = (run.avgPace / 60).toInt()
        val paceSec = (run.avgPace % 60).toInt()
        
        return buildString {
            appendLine("🏃 Run Summary")
            appendLine("━━━━━━━━━━━━━━━━")
            appendLine("📏 Distance: ${String.format("%.2f", distanceKm)} km")
            appendLine("⏱️ Duration: ${durationMin} min")
            appendLine("⚡ Avg Pace: ${paceMin}:${String.format("%02d", paceSec)} /km")
            appendLine("❤️ Avg HR: ${run.avgHeartRate} bpm")
            appendLine("📈 Max HR: ${run.maxHeartRate} bpm")
            appendLine("⛰️ Elevation: ${run.elevationGain.toInt()} m")
            appendLine()
            appendLine("🎯 Training Load: ${trainingLoad.name.lowercase().replaceFirstChar { it.uppercase() }}")
            appendLine("💤 Recovery: ${recovery.name.lowercase().replace("_", " ").replaceFirstChar { it.uppercase() }}")
        }
    }
}
