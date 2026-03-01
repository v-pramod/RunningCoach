package com.stravacoach.data.local.entity

import com.stravacoach.domain.model.Run
import org.junit.Assert.*
import org.junit.Test

class RunEntityTest {

    @Test
    fun `toDomain converts entity to domain model`() {
        val entity = RunEntity(
            id = 1L,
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
        
        val domain = entity.toDomain()
        
        assertEquals(1L, domain.id)
        assertEquals(1000L, domain.startTime)
        assertEquals(1800L, domain.duration)
        assertEquals(5000.0, domain.distance, 0.001)
        assertEquals("Great run!", domain.coachFeedback)
    }

    @Test
    fun `fromDomain converts domain to entity model`() {
        val domain = Run(
            id = 2L,
            startTime = 2000L,
            duration = 3600L,
            distance = 10000.0,
            avgPace = 360.0,
            maxPace = 320.0,
            avgHeartRate = 145,
            maxHeartRate = 170,
            elevationGain = 100.0,
            coachFeedback = "Nice workout",
            fileName = "run2.fit"
        )
        
        val entity = RunEntity.fromDomain(domain)
        
        assertEquals(2L, entity.id)
        assertEquals(2000L, entity.startTime)
        assertEquals(10000.0, entity.distance, 0.001)
        assertEquals("Nice workout", entity.coachFeedback)
    }

    @Test
    fun `round trip conversion preserves data`() {
        val original = Run(
            id = 5L,
            startTime = 5000L,
            duration = 2700L,
            distance = 7500.0,
            avgPace = 360.0,
            maxPace = 300.0,
            avgHeartRate = 155,
            maxHeartRate = 180,
            elevationGain = 75.0,
            coachFeedback = "Good pace",
            fileName = "morning.fit"
        )
        
        val entity = RunEntity.fromDomain(original)
        val converted = entity.toDomain()
        
        assertEquals(original.id, converted.id)
        assertEquals(original.startTime, converted.startTime)
        assertEquals(original.duration, converted.duration)
        assertEquals(original.distance, converted.distance, 0.001)
        assertEquals(original.avgPace, converted.avgPace, 0.001)
        assertEquals(original.avgHeartRate, converted.avgHeartRate)
    }
}
