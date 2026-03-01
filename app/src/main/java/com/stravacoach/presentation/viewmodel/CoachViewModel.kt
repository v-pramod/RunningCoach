package com.stravacoach.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.stravacoach.domain.model.Run
import com.stravacoach.domain.repository.RunRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CoachUiState(
    val recentRuns: List<Run> = emptyList(),
    val totalRuns: Int = 0,
    val totalDistance: Double = 0.0,
    val averagePace: Double = 0.0,
    val isLoading: Boolean = false,
    val tips: List<String> = defaultTips
) {
    companion object {
        val defaultTips = listOf(
            "🏃 Start with a 5-minute warm-up before each run",
            "💧 Stay hydrated - drink water before, during, and after your run",
            "👟 Replace your running shoes every 300-500 miles",
            "😴 Get 7-9 hours of sleep for optimal recovery",
            "🍌 Eat a light snack 30-60 minutes before running",
            "🧘 Include rest days to prevent overtraining",
            "📈 Gradually increase your mileage by no more than 10% per week",
            "🏔️ Include hill training to build strength and endurance"
        )
    }
}

@HiltViewModel
class CoachViewModel @Inject constructor(
    private val runRepository: RunRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CoachUiState())
    val uiState: StateFlow<CoachUiState> = _uiState.asStateFlow()

    init {
        loadCoachData()
    }

    private fun loadCoachData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            
            val runs = runRepository.getAllRuns().first()
            
            val totalDistance = runs.sumOf { it.distance }
            val averagePace = if (runs.isNotEmpty()) {
                runs.map { it.avgPace }.average()
            } else 0.0
            
            // Get personalized tips based on recent runs
            val tips = generatePersonalizedTips(runs)
            
            _uiState.value = _uiState.value.copy(
                recentRuns = runs.take(5),
                totalRuns = runs.size,
                totalDistance = totalDistance,
                averagePace = averagePace,
                isLoading = false,
                tips = tips
            )
        }
    }

    private fun generatePersonalizedTips(runs: List<Run>): List<String> {
        val tips = mutableListOf<String>()
        
        if (runs.isEmpty()) {
            return CoachUiState.defaultTips
        }
        
        val recentRuns = runs.take(7)
        val avgDistance = recentRuns.map { it.distance }.average()
        
        // Based on recent training patterns
        when {
            avgDistance < 3000 -> {
                tips.add("🌱 You're building your base. Focus on consistency over distance.")
                tips.add("💪 Try adding short walk intervals to build running endurance.")
            }
            avgDistance in 3000.0..6000.0 -> {
                tips.add("📈 Good intermediate base! Work on pace consistency.")
                tips.add("⏱️ Try interval training once a week to improve speed.")
            }
            else -> {
                tips.add("🔥 Strong base! Include a recovery week every 4th week.")
                tips.add("🏔️ Great distance - add hill repeats for climbing strength.")
            }
        }
        
        // Add general tips
        tips.addAll(CoachUiState.defaultTips.shuffled().take(4))
        
        return tips
    }

    fun refresh() {
        loadCoachData()
    }
}
