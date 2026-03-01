package com.stravacoach.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.stravacoach.data.local.entity.RunDetailEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RunDetailDao {
    @Query("SELECT * FROM run_details WHERE runId = :runId ORDER BY timestamp ASC")
    fun getDetailsForRun(runId: Long): Flow<List<RunDetailEntity>>

    @Query("SELECT * FROM run_details WHERE runId = :runId ORDER BY timestamp ASC")
    suspend fun getDetailsForRunOnce(runId: Long): List<RunDetailEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDetails(details: List<RunDetailEntity>)

    @Query("DELETE FROM run_details WHERE runId = :runId")
    suspend fun deleteDetailsForRun(runId: Long)
}
