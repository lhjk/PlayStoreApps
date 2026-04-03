package com.paperclip.tipcalculator.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.paperclip.tipcalculator.data.SettingsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.util.Currency
import java.util.Locale

data class CalculatorState(
    val billAmount: String = "",
    val tipPercentage: Double = 0.18,
    val splitCount: Int = 1,
    val tipAmount: Double = 0.0,
    val totalAmount: Double = 0.0,
    val perPersonAmount: Double = 0.0
)

class CalculatorViewModel(application: Application) : AndroidViewModel(application) {
    
    private val settingsRepository = (application as com.paperclip.tipcalculator.TipCalculatorApplication).settingsRepository
    
    private val _state = MutableStateFlow(CalculatorState())
    val state: StateFlow<CalculatorState> = _state.asStateFlow()
    
    private val _defaultTipPercentage = MutableStateFlow(0.18)
    val defaultTipPercentage: StateFlow<Double> = _defaultTipPercentage.asStateFlow()
    
    init {
        viewModelScope.launch {
            settingsRepository.defaultTipPercentage.collect { percentage ->
                _defaultTipPercentage.value = percentage
                _state.value = _state.value.copy(tipPercentage = percentage)
                calculate()
            }
        }
    }
    
    fun setBillAmount(amount: String) {
        // Only allow valid numeric input
        val sanitized = amount.filter { it.isDigit() || it == '.' }
        val decimalCount = sanitized.count { it == '.' }
        
        if (decimalCount <= 1) {
            // Limit to 2 decimal places
            val parts = sanitized.split(".")
            val formatted = if (parts.size == 2 && parts[1].length > 2) {
                "${parts[0]}.${parts[1].take(2)}"
            } else {
                sanitized
            }
            
            _state.value = _state.value.copy(billAmount = formatted)
            calculate()
        }
    }
    
    fun setTipPercentage(percentage: Double) {
        _state.value = _state.value.copy(tipPercentage = percentage)
        calculate()
    }
    
    fun setSplitCount(count: Int) {
        val validCount = count.coerceIn(1, 4)
        _state.value = _state.value.copy(splitCount = validCount)
        calculate()
    }
    
    fun clearBill() {
        _state.value = _state.value.copy(billAmount = "")
        calculate()
    }
    
    fun saveDefaultTipPercentage(percentage: Double) {
        viewModelScope.launch {
            settingsRepository.setDefaultTipPercentage(percentage)
        }
    }
    
    private fun calculate() {
        val bill = _state.value.billAmount.toDoubleOrNull() ?: 0.0
        val tipPercent = _state.value.tipPercentage
        val splits = _state.value.splitCount
        
        val tip = bill * tipPercent
        val total = bill + tip
        val perPerson = if (splits > 0) total / splits else total
        
        _state.value = _state.value.copy(
            tipAmount = tip,
            totalAmount = total,
            perPersonAmount = perPerson
        )
    }
    
    fun formatCurrency(amount: Double): String {
        val format = NumberFormat.getCurrencyInstance(Locale.getDefault())
        return format.format(amount)
    }
    
    fun formatPercentage(percentage: Double): String {
        return "${(percentage * 100).toInt()}%"
    }
}