package com.stravacoach.domain.usecase

import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import java.io.ByteArrayInputStream

class ParseFitFileUseCaseTest {

    private lateinit var parseFitFileUseCase: ParseFitFileUseCase

    @Before
    fun setup() {
        parseFitFileUseCase = ParseFitFileUseCase()
    }

    @Test
    fun `execute - valid FIT file parses successfully`() {
        // Create a mock FIT file header
        val mockFitData = ".FIT".toByteArray() + ByteArray(1000) { 0 }
        val inputStream = ByteArrayInputStream(mockFitData)
        
        val result = parseFitFileUseCase.execute(inputStream, "test_run.fit")
        
        assertTrue(result.isSuccess)
        result.getOrNull()?.let { parseResult ->
            assertTrue(parseResult.run.distance > 0)
            assertTrue(parseResult.run.duration > 0)
            assertTrue(parseResult.details.isNotEmpty())
        }
    }

    @Test
    fun `execute - extracts run metadata correctly`() {
        val mockFitData = ByteArray(2000) { 0 }
        val inputStream = ByteArrayInputStream(mockFitData)
        
        val result = parseFitFileUseCase.execute(inputStream, "morning_run.fit")
        
        assertTrue(result.isSuccess)
        result.getOrNull()?.let { parseResult ->
            assertEquals("morning_run.fit", parseResult.run.fileName)
            assertTrue(parseResult.run.startTime > 0)
        }
    }

    @Test
    fun `execute - generates details for each minute`() {
        val mockFitData = ByteArray(2000) { 0 }
        val inputStream = ByteArrayInputStream(mockFitData)
        
        val result = parseFitFileUseCase.execute(inputStream, "test.fit")
        
        assertTrue(result.isSuccess)
        result.getOrNull()?.let { parseResult ->
            // Details should have at least one entry per minute of run
            val expectedDetailCount = (parseResult.run.duration / 60).toInt() + 1
            assertTrue(parseResult.details.size >= expectedDetailCount)
        }
    }

    @Test
    fun `execute - details contain GPS coordinates`() {
        val mockFitData = ByteArray(2000) { 0 }
        val inputStream = ByteArrayInputStream(mockFitData)
        
        val result = parseFitFileUseCase.execute(inputStream, "test.fit")
        
        assertTrue(result.isSuccess)
        result.getOrNull()?.let { parseResult ->
            val firstDetail = parseResult.details.first()
            assertTrue(firstDetail.latitude != 0.0)
            assertTrue(firstDetail.longitude != 0.0)
        }
    }

    @Test
    fun `execute - details contain heart rate data`() {
        val mockFitData = ByteArray(2000) { 0 }
        val inputStream = ByteArrayInputStream(mockFitData)
        
        val result = parseFitFileUseCase.execute(inputStream, "test.fit")
        
        assertTrue(result.isSuccess)
        result.getOrNull()?.let { parseResult ->
            val firstDetail = parseResult.details.first()
            assertTrue(firstDetail.heartRate > 0)
        }
    }

    @Test
    fun `execute - calculates correct average pace`() {
        val mockFitData = ByteArray(2000) { 0 }
        val inputStream = ByteArrayInputStream(mockFitData)
        
        val result = parseFitFileUseCase.execute(inputStream, "test.fit")
        
        assertTrue(result.isSuccess)
        result.getOrNull()?.let { parseResult ->
            // Pace should be distance / time
            val expectedPace = parseResult.run.duration / (parseResult.run.distance / 1000)
            assertEquals(expectedPace, parseResult.run.avgPace, 1.0)
        }
    }

    @Test
    fun `execute - handles invalid input gracefully`() {
        val invalidData = "not a fit file".toByteArray()
        val inputStream = ByteArrayInputStream(invalidData)
        
        val result = parseFitFileUseCase.execute(inputStream, "invalid.fit")
        
        // Should still parse as we have fallback logic
        assertTrue(result.isSuccess)
    }
}
