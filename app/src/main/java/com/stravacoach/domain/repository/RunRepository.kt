package com.stravacoach.domain.repository

import com.stravacoach.domain.model.Run
import com.stravacoach.domain.model.RunDetail
import kotlinx.coroutines.flow.Flow

interface RunRepository {
    fun getAllRuns(): Flow<List<Run>>
    fun getRecentRuns(limit: Int): Flow<List<Run>>
    suspend fun getRunById(id: Long): Run?
    suspend fun saveRun(run: Run): Long
    suspend fun deleteRun(id: Long)
    suspend fun getRunCount(): Int
    fun getRunDetails(runId: Long): Flow<List<RunDetail>>
    suspend fun saveRunDetails(details: List<RunDetail>)
}
