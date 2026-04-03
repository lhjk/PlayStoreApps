package com.tipcalculator.pro.domain.repository

import com.tipcalculator.pro.domain.model.AppSettings
import com.tipcalculator.pro.domain.model.DarkMode
import com.tipcalculator.pro.domain.model.RoundMode
import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    fun getSettings(): Flow<AppSettings>
    suspend fun updateDefaultTipPercentage(percentage: Int)
    suspend fun updateCurrencyCode(currencyCode: String)
    suspend fun updateDarkMode(darkMode: DarkMode)
    suspend fun updateRoundMode(roundMode: RoundMode)
}