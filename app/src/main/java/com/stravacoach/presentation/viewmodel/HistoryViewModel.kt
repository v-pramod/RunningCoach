package com.stravacoach.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.stravacoach.domain.model.Run
import com.stravacoach.domain.repository.RunRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HistoryUiState(
    val runs: List<Run> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class HistoryViewModel @Inject constructor(
    private val runRepository: RunRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HistoryUiState())
    val uiState: StateFlow<HistoryUiState> = _uiState.asStateFlow()

    init {
        loadRuns()
    }

    private fun loadRuns() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            runRepository.getAllRuns().collect { runs ->
                _uiState.value = _uiState.value.copy(
                    runs = runs,
                    isLoading = false
                )
            }
        }
    }

    fun deleteRun(runId: Long) {
        viewModelScope.launch {
            try {
                runRepository.deleteRun(runId)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = "Failed to delete run: ${e.message}"
                )
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}
