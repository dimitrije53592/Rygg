package com.beyondperception.rygg.core.di

import android.content.Context
import androidx.room.Room
import com.beyondperception.rygg.core.database.RyggDatabase
import com.beyondperception.rygg.feature.library.data.local.GpxFileEntryDao
import com.beyondperception.rygg.feature.library.data.local.RouteImageDao
import com.beyondperception.rygg.feature.map.data.local.RouteOverviewDao
import com.beyondperception.rygg.feature.record.data.local.RecordingDao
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
    fun provideDatabase(@ApplicationContext context: Context): RyggDatabase =
        Room.databaseBuilder(context, RyggDatabase::class.java, "rygg.db")
            .build()

    @Provides
    fun provideGpxFileEntryDao(database: RyggDatabase): GpxFileEntryDao = database.gpxFileEntryDao()

    @Provides
    fun provideRecordingDao(database: RyggDatabase): RecordingDao = database.recordingDao()

    @Provides
    fun provideRouteOverviewDao(database: RyggDatabase): RouteOverviewDao = database.routeOverviewDao()

    @Provides
    fun provideRouteImageDao(database: RyggDatabase): RouteImageDao = database.routeImageDao()
}
