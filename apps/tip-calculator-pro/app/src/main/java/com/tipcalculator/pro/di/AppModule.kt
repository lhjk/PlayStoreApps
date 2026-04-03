package com.tipcalculator.pro.di

import android.content.Context
import androidx.room.Room
import com.tipcalculator.pro.data.local.AppDatabase
import com.tipcalculator.pro.data.local.CalculationHistoryDao
import com.tipcalculator.pro.data.repository.CalculationRepositoryImpl
import com.tipcalculator.pro.data.repository.SettingsRepositoryImpl
import com.tipcalculator.pro.domain.repository.CalculationRepository
import com.tipcalculator.pro.domain.repository.SettingsRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context.applicationContext,
            AppDatabase::class.java,
            "tip_calculator.db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideCalculationHistoryDao(database: AppDatabase): CalculationHistoryDao {
        return database.calculationHistoryDao()
    }

    @Provides
    @Singleton
    fun provideCalculationRepository(
        impl: CalculationRepositoryImpl
    ): CalculationRepository = impl

    @Provides
    @Singleton
    fun provideSettingsRepository(
        impl: SettingsRepositoryImpl
    ): SettingsRepository = impl
}
