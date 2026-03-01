package com.stravacoach.domain.model

import org.junit.Assert.*
import org.junit.Test

class RunTest {

    @Test
    fun `Run - creates with correct default values`() {
        val run = Run(
            startTime = 1000L,
            duration = 1800L,
            distance = 5000.0,
            avgPace = 360.0,
            maxPace = 400.0,
            avgHeartRate = 150,
            maxHeartRate = 175,
            elevationGain = 50.0,
            coachFeedback = "Great run!",
            fileName = "test.fit"
        )
        
        assertEquals(0L, run.id)
        assertEquals(1000L, run.startTime)
        assertEquals(1800L, run.duration)
        assertEquals(5000.0, run.distance, 0.001)
        assertEquals(360.0, run.avgPace, 0.001)
        assertEquals(400.0, run.maxPace, 0.001)
        assertEquals(150, run.avgHeartRate)
        assertEquals(175, run.maxHeartRate)
        assertEquals(50.0, run.elevationGain, 0.001)
        assertEquals("Great run!", run.coachFeedback)
        assertEquals("test.fit", run.fileName)
    }

    @Test
    fun `Run - copy creates new instance with updated values`() {
        val original = Run(
            startTime = 1000L,
            duration = 1800L,
            distance = 5000.0,
            avgPace = 360.0,
            maxPace = 400.0,
            avgHeartRate = 150,
            maxHeartRate = 175,
            elevationGain = 50.0,
            coachFeedback = "",
            fileName = "test.fit"
        )
        
        val copied = original.copy(id = 5L, coachFeedback = "Updated feedback")
        
        assertEquals(5L, copied.id)
        assertEquals("Updated feedback", copied.coachFeedback)
        assertEquals(original.startTime, copied.startTime)
        assertEquals(original.distance, copied.distance, 0.001)
    }
}

class RunDetailTest {

    @Test
    fun `RunDetail - creates with correct values`() {
        val detail = RunDetail(
            id = 0L,
            runId = 1L,
            timestamp = 1000L,
            latitude = 37.7749,
            longitude = -122.4194,
            altitude = 100.0,
            heartRate = 150,
            speed = 3.5
        )
        
        assertEquals(0L, detail.id)
        assertEquals(1L, detail.runId)
        assertEquals(1000L, detail.timestamp)
        assertEquals(37.7749, detail.latitude, 0.0001)
        assertEquals(-122.4194, detail.longitude, 0.0001)
        assertEquals(100.0, detail.altitude, 0.001)
        assertEquals(150, detail.heartRate)
        assertEquals(3.5, detail.speed, 0.001)
    }
}

class CoachFeedbackTest {

    @Test
    fun `CoachFeedback - creates with all fields`() {
        val feedback = CoachFeedback(
            summary = "Great run!",
            paceAnalysis = "Consistent pace",
            heartRateAnalysis = "Good HR zones",
            suggestions = listOf("Run more", "Rest well"),
            trainingLoad = TrainingLoad.MODERATE,
            recoveryRecommendation = RecoveryRecommendation.NORMAL_TRAINING
        )
        
        assertEquals("Great run!", feedback.summary)
        assertEquals("Consistent pace", feedback.paceAnalysis)
        assertEquals("Good HR zones", feedback.heartRateAnalysis)
        assertEquals(2, feedback.suggestions.size)
        assertEquals(TrainingLoad.MODERATE, feedback.trainingLoad)
        assertEquals(RecoveryRecommendation.NORMAL_TRAINING, feedback.recoveryRecommendation)
    }

    @Test
    fun `TrainingLoad - has correct values`() {
        assertEquals(4, TrainingLoad.values().size)
        assertNotNull(TrainingLoad.LIGHT)
        assertNotNull(TrainingLoad.MODERATE)
        assertNotNull(TrainingLoad.HARD)
        assertNotNull(TrainingLoad.VERY_HARD)
    }

    @Test
    fun `RecoveryRecommendation - has correct values`() {
        assertEquals(4, RecoveryRecommendation.values().size)
        assertNotNull(RecoveryRecommendation.REST_DAY)
        assertNotNull(RecoveryRecommendation.LIGHT_ACTIVITY)
        assertNotNull(RecoveryRecommendation.NORMAL_TRAINING)
        assertNotNull(RecoveryRecommendation.PUSH_IT)
    }
}
