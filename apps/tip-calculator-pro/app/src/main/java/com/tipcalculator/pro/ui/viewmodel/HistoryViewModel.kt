package com.tipcalculator.pro.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tipcalculator.pro.domain.model.CalculationHistory
import com.tipcalculator.pro.domain.repository.CalculationRepository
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
class HistoryViewModel @Inject constructor(
    private val calculationRepository: CalculationRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HistoryUiState())
    val uiState: StateFlow<HistoryUiState> = _uiState.asStateFlow()

    init {
        calculationRepository.getRecentCalculations(50)
            .onEach { history ->
                _uiState.update { it.copy(history = history, isLoading = false) }
            }
            .launchIn(viewModelScope)
    }

    fun deleteCalculation(id: Long) {
        viewModelScope.launch {
            calculationRepository.deleteCalculation(id)
        }
    }

    fun clearHistory() {
        viewModelScope.launch {
            calculationRepository.clearHistory()
        }
    }
}

data class HistoryUiState(
    val history: List<CalculationHistory> = emptyList(),
    val isLoading: Boolean = true
)
