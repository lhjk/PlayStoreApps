package com.tipcalculator.pro.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tipcalculator.pro.domain.model.AppSettings
import com.tipcalculator.pro.domain.model.CalculationResult
import com.tipcalculator.pro.domain.repository.SettingsRepository
import com.tipcalculator.pro.domain.usecase.CalculateTipUseCase
import com.tipcalculator.pro.domain.usecase.SaveCalculationUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CalculatorViewModel @Inject constructor(
    private val calculateTipUseCase: CalculateTipUseCase,
    private val saveCalculationUseCase: SaveCalculationUseCase,
    private val settingsRepository: SettingsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CalculatorUiState())
    val uiState: StateFlow<CalculatorUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            settingsRepository.getSettings().collect { settings ->
                _uiState.update { it.copy(
                    settings = settings,
                    tipPercentage = settings.defaultTipPercentage
                ) }
            }
        }
    }

    fun updateBillAmount(amount: String) {
        val billAmount = amount.toDoubleOrNull() ?: 0.0
        _uiState.update { it.copy(billAmount = billAmount) }
        recalculate()
    }

    fun updateTipPercentage(percentage: Int) {
        _uiState.update { it.copy(tipPercentage = percentage) }
        recalculate()
    }

    fun updateSplitCount(count: Int) {
        _uiState.update { it.copy(splitCount = count.coerceIn(1, 20)) }
        recalculate()
    }

    fun incrementSplit() {
        if (_uiState.value.splitCount < 20) {
            updateSplitCount(_uiState.value.splitCount + 1)
        }
    }

    fun decrementSplit() {
        if (_uiState.value.splitCount > 1) {
            updateSplitCount(_uiState.value.splitCount - 1)
        }
    }

    private fun recalculate() {
        viewModelScope.launch {
            val state = _uiState.value
            if (state.billAmount > 0) {
                val result = calculateTipUseCase(
                    billAmount = state.billAmount,
                    tipPercentage = state.tipPercentage,
                    splitCount = state.splitCount
                )
                _uiState.update { it.copy(calculationResult = result) }
            } else {
                _uiState.update { it.copy(calculationResult = null) }
            }
        }
    }

    fun saveCalculation() {
        viewModelScope.launch {
            _uiState.value.calculationResult?.let { result ->
                saveCalculationUseCase(result)
            }
        }
    }
}

data class CalculatorUiState(
    val billAmount: Double = 0.0,
    val tipPercentage: Int = 18,
    val splitCount: Int = 1,
    val calculationResult: CalculationResult? = null,
    val settings: AppSettings = AppSettings()
)
