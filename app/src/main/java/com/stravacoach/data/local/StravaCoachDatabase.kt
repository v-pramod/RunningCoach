package com.stravacoach.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.stravacoach.data.local.dao.RunDao
import com.stravacoach.data.local.dao.RunDetailDao
import com.stravacoach.data.local.entity.RunDetailEntity
import com.stravacoach.data.local.entity.RunEntity

@Database(
    entities = [RunEntity::class, RunDetailEntity::class],
    version = 1,
    exportSchema = false
)
abstract class StravaCoachDatabase : RoomDatabase() {
    abstract fun runDao(): RunDao
    abstract fun runDetailDao(): RunDetailDao
}
