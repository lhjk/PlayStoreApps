package com.paperclip.unitconverter.di

import android.content.Context
import com.paperclip.unitconverter.data.local.ConverterDatabase
import com.paperclip.unitconverter.data.local.PreferencesDataSource
import com.paperclip.unitconverter.data.remote.CurrencyApiService
import com.paperclip.unitconverter.data.remote.NetworkModule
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
    fun provideDatabase(@ApplicationContext context: Context): ConverterDatabase {
        return ConverterDatabase.getInstance(context)
    }

    @Provides
    @Singleton
    fun provideFavoriteDao(database: ConverterDatabase) = database.favoriteConversionDao()

    @Provides
    @Singleton
    fun provideCurrencyRateDao(database: ConverterDatabase) = database.currencyRateDao()

    @Provides
    @Singleton
    fun provideCurrencyApiService(): CurrencyApiService {
        return NetworkModule.provideCurrencyApiService()
    }

    @Provides
    @Singleton
    fun providePreferencesDataSource(
        @ApplicationContext context: Context
    ): PreferencesDataSource {
        return PreferencesDataSource(context)
    }
}
