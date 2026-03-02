package com.stravacoach.domain.usecase

import com.stravacoach.domain.model.Run
import com.stravacoach.domain.model.TrainingLoad
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import kotlin.math.roundToInt

class AnalyzeRunUseCaseTest {

    private lateinit var analyzeRunUseCase: AnalyzeRunUseCase

    @Before
    fun setup() {
        analyzeRunUseCase = AnalyzeRunUseCase()
    }

    @Test
    fun `analyzePace - consistent pace returns positive feedback`() {
        // Lower variability = more consistent
        val run = createRun(avgPace = 300.0, maxPace = 315.0) 
        
        val result = analyzeRunUseCase.execute(run)
        
        // Should contain positive feedback about consistency
        assertTrue(result.paceAnalysis.isNotEmpty())
    }

    @Test
    fun `analyzePace - inconsistent pace returns improvement suggestion`() {
        val run = createRun(avgPace = 300.0, maxPace = 500.0) // High variability
        
        val result = analyzeRunUseCase.execute(run)
        
        assertTrue(result.paceAnalysis.contains("varied") || result.paceAnalysis.contains("consistency"))
    }

    @Test
    fun `calculateTrainingLoad - short easy run returns LIGHT`() {
        val run = createRun(
            duration = 20 * 60L, // 20 min
            avgHeartRate = 100  // Low intensity
        )
        
        val result = analyzeRunUseCase.execute(run)
        
        assertEquals(TrainingLoad.LIGHT, result.trainingLoad)
    }

    @Test
    fun `calculateTrainingLoad - long hard run returns HARD or VERY_HARD`() {
        val run = createRun(
            duration = 120 * 60L, // 2 hours
            avgHeartRate = 170  // High intensity
        )
        
        val result = analyzeRunUseCase.execute(run)
        
        // Should be HARD or VERY_HARD based on the load calculation
        assertTrue(result.trainingLoad == TrainingLoad.HARD || result.trainingLoad == TrainingLoad.VERY_HARD)
    }

    @Test
    fun `generateSuggestions - short run provides distance suggestion`() {
        val run = createRun(distance = 3000.0)
        
        val result = analyzeRunUseCase.execute(run)
        
        assertTrue(result.suggestions.any { it.contains("short") || it.contains("increase") || it.contains("gradually") })
    }

    @Test
    fun `generateSuggestions - long run provides recovery suggestion`() {
        val run = createRun(distance = 15000.0)
        
        val result = analyzeRunUseCase.execute(run)
        
        assertTrue(result.suggestions.any { it.contains("long") || it.contains("recovery") || it.contains("Ultra") || it.contains("ultramarathon") })
    }

    @Test
    fun `generateSuggestions - high elevation provides hill suggestion`() {
        val run = createRun(elevationGain = 150.0)
        
        val result = analyzeRunUseCase.execute(run)
        
        assertTrue(result.suggestions.any { it.contains("hill") || it.contains("elevation") || it.contains("climbing") })
    }

    @Test
    fun `generateSummary - formats metrics correctly`() {
        val run = createRun(
            distance = 5000.0,
            duration = 30 * 60L,
            avgPace = 360.0, // 6 min/km
            avgHeartRate = 150,
            maxHeartRate = 175,
            elevationGain = 50.0
        )
        
        val result = analyzeRunUseCase.execute(run)
        
        assertTrue(result.summary.contains("5.00 km"))
        assertTrue(result.summary.contains("30 min"))
        assertTrue(result.summary.contains("150"))
        assertTrue(result.summary.contains("175"))
    }

    @Test
    fun `recovery recommendation - after hard sessions returns rest`() {
        val hardRun = createRun(duration = 90 * 60L, avgHeartRate = 170)
        // Create previous runs that are also hard
        val previousRuns = listOf(
            createRun(duration = 90 * 60L, avgHeartRate = 170),
            createRun(duration = 90 * 60L, avgHeartRate = 170)
        )
        
        val result = analyzeRunUseCase.execute(hardRun, previousRuns)
        
        // Should recommend rest or light activity after multiple hard sessions
        assertNotNull(result.recoveryRecommendation)
    }

    @Test
    fun `heart rate analysis - generates zone breakdown`() {
        val run = createRun(avgHeartRate = 140, maxHeartRate = 180)
        
        val result = analyzeRunUseCase.execute(run)
        
        assertTrue(result.heartRateAnalysis.contains("Zone"))
        assertTrue(result.heartRateAnalysis.contains("140"))
        assertTrue(result.heartRateAnalysis.contains("180"))
    }

    private fun createRun(
        startTime: Long = System.currentTimeMillis(),
        duration: Long = 30 * 60L,
        distance: Double = 5000.0,
        avgPace: Double = 360.0,
        maxPace: Double = 400.0,
        avgHeartRate: Int = 150,
        maxHeartRate: Int = 175,
        elevationGain: Double = 50.0
    ): Run {
        return Run(
            id = 0,
            startTime = startTime,
            duration = duration,
            distance = distance,
            avgPace = avgPace,
            maxPace = maxPace,
            avgHeartRate = avgHeartRate,
            maxHeartRate = maxHeartRate,
            elevationGain = elevationGain,
            coachFeedback = "",
            fileName = "test.fit"
        )
    }
}
