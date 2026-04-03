package com.tipcalculator.pro.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.tipcalculator.pro.domain.model.AppSettings
import com.tipcalculator.pro.domain.model.DarkMode
import com.tipcalculator.pro.domain.model.RoundMode
import com.tipcalculator.pro.domain.repository.SettingsRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

@Singleton
class SettingsRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : SettingsRepository {

    private object Keys {
        val DEFAULT_TIP = intPreferencesKey("default_tip_percentage")
        val CURRENCY_CODE = stringPreferencesKey("currency_code")
        val DARK_MODE = stringPreferencesKey("dark_mode")
        val ROUND_MODE = stringPreferencesKey("round_mode")
    }

    override fun getSettings(): Flow<AppSettings> {
        return context.dataStore.data.map { preferences ->
            AppSettings(
                defaultTipPercentage = preferences[Keys.DEFAULT_TIP] ?: 18,
                currencyCode = preferences[Keys.CURRENCY_CODE] ?: "USD",
                darkMode = DarkMode.valueOf(preferences[Keys.DARK_MODE] ?: "SYSTEM"),
                roundMode = RoundMode.valueOf(preferences[Keys.ROUND_MODE] ?: "NONE")
            )
        }
    }

    override suspend fun updateDefaultTipPercentage(percentage: Int) {
        context.dataStore.edit { preferences ->
            preferences[Keys.DEFAULT_TIP] = percentage.coerceIn(0, 100)
        }
    }

    override suspend fun updateCurrencyCode(currencyCode: String) {
        context.dataStore.edit { preferences ->
            preferences[Keys.CURRENCY_CODE] = currencyCode
        }
    }

    override suspend fun updateDarkMode(darkMode: DarkMode) {
        context.dataStore.edit { preferences ->
            preferences[Keys.DARK_MODE] = darkMode.name
        }
    }

    override suspend fun updateRoundMode(roundMode: RoundMode) {
        context.dataStore.edit { preferences ->
            preferences[Keys.ROUND_MODE] = roundMode.name
        }
    }
}
