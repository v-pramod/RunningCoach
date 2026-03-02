package com.stravacoach.di

import android.content.Context
import androidx.room.Room
import com.stravacoach.data.local.StravaCoachDatabase
import com.stravacoach.data.local.dao.RunDao
import com.stravacoach.data.local.dao.RunDetailDao
import com.stravacoach.data.repository.RunRepositoryImpl
import com.stravacoach.domain.repository.RunRepository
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
    fun provideDatabase(@ApplicationContext context: Context): StravaCoachDatabase {
        return Room.databaseBuilder(
            context,
            StravaCoachDatabase::class.java,
            "runningcoach.db"
        ).build()
    }

    @Provides
    fun provideRunDao(database: StravaCoachDatabase): RunDao = database.runDao()

    @Provides
    fun provideRunDetailDao(database: StravaCoachDatabase): RunDetailDao = database.runDetailDao()
}

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindRunRepository(impl: RunRepositoryImpl): RunRepository
}
