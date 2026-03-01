package com.stravacoach.data.local.entity

import com.stravacoach.domain.model.RunDetail
import org.junit.Assert.*
import org.junit.Test

class RunDetailEntityTest {

    @Test
    fun `toDomain converts entity to domain model`() {
        val entity = RunDetailEntity(
            id = 1L,
            runId = 10L,
            timestamp = 1000L,
            latitude = 37.7749,
            longitude = -122.4194,
            altitude = 100.0,
            heartRate = 150,
            speed = 3.5
        )
        
        val domain = entity.toDomain()
        
        assertEquals(1L, domain.id)
        assertEquals(10L, domain.runId)
        assertEquals(1000L, domain.timestamp)
        assertEquals(37.7749, domain.latitude, 0.0001)
        assertEquals(150, domain.heartRate)
    }

    @Test
    fun `fromDomain converts domain to entity model`() {
        val domain = RunDetail(
            id = 2L,
            runId = 20L,
            timestamp = 2000L,
            latitude = 40.7128,
            longitude = -74.0060,
            altitude = 50.0,
            heartRate = 140,
            speed = 2.8
        )
        
        val entity = RunDetailEntity.fromDomain(domain)
        
        assertEquals(2L, entity.id)
        assertEquals(20L, entity.runId)
        assertEquals(40.7128, entity.latitude, 0.0001)
        assertEquals(140, entity.heartRate)
    }

    @Test
    fun `round trip conversion preserves GPS data`() {
        val original = RunDetail(
            id = 3L,
            runId = 30L,
            timestamp = 3000L,
            latitude = 51.5074,
            longitude = -0.1278,
            altitude = 11.0,
            heartRate = 145,
            speed = 3.2
        )
        
        val entity = RunDetailEntity.fromDomain(original)
        val converted = entity.toDomain()
        
        assertEquals(original.id, converted.id)
        assertEquals(original.runId, converted.runId)
        assertEquals(original.latitude, converted.latitude, 0.0001)
        assertEquals(original.longitude, converted.longitude, 0.0001)
        assertEquals(original.altitude, converted.altitude, 0.001)
    }

    @Test
    fun `round trip conversion preserves speed data`() {
        val original = RunDetail(
            id = 4L,
            runId = 40L,
            timestamp = 4000L,
            latitude = 0.0,
            longitude = 0.0,
            altitude = 0.0,
            heartRate = 160,
            speed = 4.5
        )
        
        val entity = RunDetailEntity.fromDomain(original)
        val converted = entity.toDomain()
        
        assertEquals(original.speed, converted.speed, 0.001)
        assertEquals(original.heartRate, converted.heartRate)
    }
}
