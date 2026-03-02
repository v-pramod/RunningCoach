package com.runningcoach.di

import android.content.Context
import androidx.room.Room
import com.runningcoach.data.local.RunningCoachDatabase
import com.runningcoach.data.local.dao.RunDao
import com.runningcoach.data.local.dao.RunDetailDao
import com.runningcoach.data.repository.RunRepositoryImpl
import com.runningcoach.domain.repository.RunRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): RunningCoachDatabase {
        return Room.databaseBuilder(
            context,
            RunningCoachDatabase::class.java,
            "runningcoach.db"
        ).build()
    }

    @Provides
    fun provideRunDao(database: RunningCoachDatabase): RunDao = database.runDao()

    @Provides
    fun provideRunDetailDao(database: RunningCoachDatabase): RunDetailDao = database.runDetailDao()
}

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindRunRepository(impl: RunRepositoryImpl): RunRepository
}
