package com.paperclip.unitconverter.ui.convert

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.paperclip.unitconverter.data.model.ConversionUnit
import com.paperclip.unitconverter.data.model.UnitCategory
import com.paperclip.unitconverter.data.repository.ConverterRepository
import com.paperclip.unitconverter.data.repository.CurrencyRepository
import com.paperclip.unitconverter.data.repository.FavoritesRepository
import com.paperclip.unitconverter.data.local.PreferencesDataSource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ConvertViewModel @Inject constructor(
    private val converterRepository: ConverterRepository,
    private val favoritesRepository: FavoritesRepository,
    private val currencyRepository: CurrencyRepository,
    private val preferencesDataSource: PreferencesDataSource
) : ViewModel() {

    val currentCategory = converterRepository.currentCategory
    val fromUnit = converterRepository.fromUnit
    val toUnit = converterRepository.toUnit
    val inputValue = converterRepository.inputValue

    private val _isFavorite = MutableStateFlow(false)
    val isFavorite: StateFlow<Boolean> = _isFavorite.asStateFlow()

    private val _isUpdatingRates = MutableStateFlow(false)
    val isUpdatingRates: StateFlow<Boolean> = _isUpdatingRates.asStateFlow()

    private val _currencyError = MutableStateFlow<String?>(null)
    val currencyError: StateFlow<String?> = _currencyError.asStateFlow()

    val decimalPlaces = preferencesDataSource.decimalPlaces
        .stateIn(viewModelScope, kotlinx.coroutines.flow.SharingStarted.Lazily, 6)

    val categories = converterRepository.getAllCategories()

    val conversionResult = combine(
        inputValue,
        fromUnit,
        toUnit,
        decimalPlaces
    ) { input, from, to, places ->
        val value = input.toDoubleOrNull() ?: 0.0
        val result = converterRepository.convert(value)
        converterRepository.formatResult(result, places)
    }.stateIn(viewModelScope, kotlinx.coroutines.flow.SharingStarted.Lazily, "0")

    init {
        viewModelScope.launch {
            combine(fromUnit, toUnit) { from, to ->
                favoritesRepository.isFavorite(from, to)
            }.collect { _isFavorite.value = it }
        }

        viewModelScope.launch {
            if (currencyRepository.shouldUpdateRates()) {
                updateCurrencyRates()
            }
        }
    }

    fun setCategory(category: UnitCategory) {
        converterRepository.setCategory(category)
    }

    fun setFromUnit(unit: ConversionUnit) {
        converterRepository.setFromUnit(unit)
    }

    fun setToUnit(unit: ConversionUnit) {
        converterRepository.setToUnit(unit)
    }

    fun setInputValue(value: String) {
        converterRepository.setInputValue(value)
    }

    fun swapUnits() {
        converterRepository.swapUnits()
    }

    fun toggleFavorite() {
        viewModelScope.launch {
            if (_isFavorite.value) {
                favoritesRepository.removeFavorite(fromUnit.value, toUnit.value)
            } else {
                favoritesRepository.addFavorite(fromUnit.value, toUnit.value)
            }
        }
    }

    fun updateCurrencyRates() {
        viewModelScope.launch {
            _isUpdatingRates.value = true
            _currencyError.value = null
            val result = currencyRepository.updateRates()
            if (result.isFailure) {
                _currencyError.value = result.exceptionOrNull()?.message
            }
            _isUpdatingRates.value = false
        }
    }

    fun clearCurrencyError() {
        _currencyError.value = null
    }

    fun getUnitsForCategory(category: UnitCategory): List<ConversionUnit> {
        return converterRepository.getUnitsForCategory(category)
    }
}
