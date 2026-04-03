package com.paperclip.tipcalculator.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class SettingsRepository(private val context: Context) {
    
    companion object {
        val DEFAULT_TIP_PERCENTAGE = doublePreferencesKey("default_tip_percentage")
    }
    
    val defaultTipPercentage: Flow<Double> = context.dataStore.data.map { preferences ->
        preferences[DEFAULT_TIP_PERCENTAGE] ?: 0.18
    }
    
    suspend fun setDefaultTipPercentage(percentage: Double) {
        context.dataStore.edit { preferences ->
            preferences[DEFAULT_TIP_PERCENTAGE] = percentage
        }
    }
}