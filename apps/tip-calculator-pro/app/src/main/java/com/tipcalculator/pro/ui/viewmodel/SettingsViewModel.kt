package com.tipcalculator.pro.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tipcalculator.pro.domain.model.AppSettings
import com.tipcalculator.pro.domain.model.DarkMode
import com.tipcalculator.pro.domain.model.RoundMode
import com.tipcalculator.pro.domain.repository.SettingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val settingsRepository: SettingsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    init {
        settingsRepository.getSettings()
            .onEach { settings ->
                _uiState.update { it.copy(settings = settings, isLoading = false) }
            }
            .launchIn(viewModelScope)
    }

    fun updateDefaultTipPercentage(percentage: Int) {
        viewModelScope.launch {
            settingsRepository.updateDefaultTipPercentage(percentage)
        }
    }

    fun updateCurrencyCode(currencyCode: String) {
        viewModelScope.launch {
            settingsRepository.updateCurrencyCode(currencyCode)
        }
    }

    fun updateDarkMode(darkMode: DarkMode) {
        viewModelScope.launch {
            settingsRepository.updateDarkMode(darkMode)
        }
    }

    fun updateRoundMode(roundMode: RoundMode) {
        viewModelScope.launch {
            settingsRepository.updateRoundMode(roundMode)
        }
    }
}

data class SettingsUiState(
    val settings: AppSettings = AppSettings(),
    val isLoading: Boolean = true
)
