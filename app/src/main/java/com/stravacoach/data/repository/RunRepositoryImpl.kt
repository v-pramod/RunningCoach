package com.stravacoach.data.repository

import com.stravacoach.data.local.dao.RunDao
import com.stravacoach.data.local.dao.RunDetailDao
import com.stravacoach.data.local.entity.RunDetailEntity
import com.stravacoach.data.local.entity.RunEntity
import com.stravacoach.domain.model.Run
import com.stravacoach.domain.model.RunDetail
import com.stravacoach.domain.repository.RunRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RunRepositoryImpl @Inject constructor(
    private val runDao: RunDao,
    private val runDetailDao: RunDetailDao
) : RunRepository {

    override fun getAllRuns(): Flow<List<Run>> =
        runDao.getAllRuns().map { entities ->
            entities.map { it.toDomain() }
        }

    override fun getRecentRuns(limit: Int): Flow<List<Run>> =
        runDao.getRecentRuns(limit).map { entities ->
            entities.map { it.toDomain() }
        }

    override suspend fun getRunById(id: Long): Run? =
        runDao.getRunById(id)?.toDomain()

    override suspend fun saveRun(run: Run): Long =
        runDao.insertRun(RunEntity.fromDomain(run))

    override suspend fun deleteRun(id: Long) {
        runDao.deleteRun(id)
    }

    override suspend fun getRunCount(): Int =
        runDao.getRunCount()

    override fun getRunDetails(runId: Long): Flow<List<RunDetail>> =
        runDetailDao.getDetailsForRun(runId).map { entities ->
            entities.map { it.toDomain() }
        }

    override suspend fun saveRunDetails(details: List<RunDetail>) {
        runDetailDao.insertDetails(details.map { RunDetailEntity.fromDomain(it) })
    }
}
