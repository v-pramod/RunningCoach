package com.stravacoach.domain.usecase

import com.stravacoach.domain.model.Run
import com.stravacoach.domain.repository.RunRepository
import javax.inject.Inject

class SaveRunUseCase @Inject constructor(
    private val runRepository: RunRepository,
    private val analyzeRunUseCase: AnalyzeRunUseCase
) {
    suspend fun execute(
        parseResult: ParseFitFileUseCase.FitParseResult,
        previousRuns: List<Run> = emptyList()
    ): Run {
        // Analyze the run with AI coach
        val feedback = analyzeRunUseCase.execute(parseResult.run, previousRuns)
        
        // Create feedback string
        val feedbackText = buildString {
            appendLine(feedback.summary)
            appendLine()
            appendLine(feedback.paceAnalysis)
            appendLine()
            appendLine(feedback.heartRateAnalysis)
            if (feedback.suggestions.isNotEmpty()) {
                appendLine()
                appendLine("💡 Suggestions:")
                feedback.suggestions.forEach { appendLine("• $it") }
            }
        }
        
        // Update run with feedback
        val runWithFeedback = parseResult.run.copy(coachFeedback = feedbackText)
        
        // Save the run
        val runId = runRepository.saveRun(runWithFeedback)
        
        // Save details with the run ID
        val detailsWithRunId = parseResult.details.map { it.copy(runId = runId) }
        runRepository.saveRunDetails(detailsWithRunId)
        
        return runWithFeedback.copy(id = runId)
    }
}
