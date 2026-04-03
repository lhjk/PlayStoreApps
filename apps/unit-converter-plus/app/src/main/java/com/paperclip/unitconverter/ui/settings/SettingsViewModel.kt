package com.paperclip.unitconverter.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.paperclip.unitconverter.BuildConfig
import com.paperclip.unitconverter.data.local.PreferencesDataSource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val preferencesDataSource: PreferencesDataSource
) : ViewModel() {

    val theme: StateFlow<String> = preferencesDataSource.theme
        .stateIn(viewModelScope, kotlinx.coroutines.flow.SharingStarted.Lazily, PreferencesDataSource.THEME_SYSTEM)

    val decimalPlaces: StateFlow<Int> = preferencesDataSource.decimalPlaces
        .stateIn(viewModelScope, kotlinx.coroutines.flow.SharingStarted.Lazily, PreferencesDataSource.DEFAULT_DECIMAL_PLACES)

    val appVersion: String = BuildConfig.VERSION_NAME

    fun setTheme(theme: String) {
        viewModelScope.launch {
            preferencesDataSource.setTheme(theme)
        }
    }

    fun setDecimalPlaces(places: Int) {
        viewModelScope.launch {
            preferencesDataSource.setDecimalPlaces(places.coerceIn(2, 10))
        }
    }
}
