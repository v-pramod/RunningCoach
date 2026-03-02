package com.stravacoach.presentation.viewmodel

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.stravacoach.domain.model.Run
import com.stravacoach.domain.repository.RunRepository
import com.stravacoach.domain.usecase.ParseFitFileUseCase
import com.stravacoach.domain.usecase.SaveRunUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.io.InputStream
import javax.inject.Inject

data class HomeUiState(
    val recentRuns: List<Run> = emptyList(),
    val isLoading: Boolean = false,
    val isUploading: Boolean = false,
    val error: String? = null,
    val uploadSuccess: Boolean = false
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val runRepository: RunRepository,
    private val parseFitFileUseCase: ParseFitFileUseCase,
    private val saveRunUseCase: SaveRunUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadRecentRuns()
    }

    private fun loadRecentRuns() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            try {
                runRepository.getRecentRuns(5).collect { runs ->
                    _uiState.value = _uiState.value.copy(
                        recentRuns = runs,
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "Failed to load runs: ${e.message}"
                )
            }
        }
    }

    fun uploadFitFile(inputStream: InputStream, fileName: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isUploading = true, error = null)
            
            try {
                // Read the input stream to bytes first
                val bytes = inputStream.use { it.readBytes() }
                val byteArrayInputStream = java.io.ByteArrayInputStream(bytes)
                
                val parseResult = parseFitFileUseCase.execute(byteArrayInputStream, fileName)
                
                parseResult.fold(
                    onSuccess = { result ->
                        try {
                            // Get previous runs for coach analysis
                            val previousRuns = runRepository.getRecentRuns(10).first()
                            
                            saveRunUseCase.execute(result, previousRuns)
                            _uiState.value = _uiState.value.copy(
                                isUploading = false,
                                uploadSuccess = true
                            )
                        } catch (e: Exception) {
                            _uiState.value = _uiState.value.copy(
                                isUploading = false,
                                error = "Failed to save run: ${e.message}"
                            )
                        }
                    },
                    onFailure = { error ->
                        _uiState.value = _uiState.value.copy(
                            isUploading = false,
                            error = "Failed to parse FIT file: ${error.message}"
                        )
                    }
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isUploading = false,
                    error = "Failed to read file: ${e.message}"
                )
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }

    fun clearUploadSuccess() {
        _uiState.value = _uiState.value.copy(uploadSuccess = false)
    }
}
