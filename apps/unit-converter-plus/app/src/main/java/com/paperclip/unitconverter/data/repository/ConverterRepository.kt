package com.paperclip.unitconverter.data.repository

import com.paperclip.unitconverter.data.model.ConversionUnit
import com.paperclip.unitconverter.data.model.UnitCategory
import com.paperclip.unitconverter.domain.converter.ConversionEngine
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ConverterRepository @Inject constructor() {

    private val _currentCategory = MutableStateFlow(UnitCategory.LENGTH)
    val currentCategory: StateFlow<UnitCategory> = _currentCategory.asStateFlow()

    private val _fromUnit = MutableStateFlow<ConversionUnit>(ConversionUnit.Meter)
    val fromUnit: StateFlow<ConversionUnit> = _fromUnit.asStateFlow()

    private val _toUnit = MutableStateFlow<ConversionUnit>(ConversionUnit.Foot)
    val toUnit: StateFlow<ConversionUnit> = _toUnit.asStateFlow()

    private val _inputValue = MutableStateFlow("1")
    val inputValue: StateFlow<String> = _inputValue.asStateFlow()

    fun setCategory(category: UnitCategory) {
        _currentCategory.value = category
        val units = ConversionUnit.unitsForCategory(category)
        if (units.isNotEmpty()) {
            _fromUnit.value = units.first()
            _toUnit.value = units.getOrElse(1) { units.first() }
        }
    }

    fun setFromUnit(unit: ConversionUnit) {
        _fromUnit.value = unit
    }

    fun setToUnit(unit: ConversionUnit) {
        _toUnit.value = unit
    }

    fun swapUnits() {
        val temp = _fromUnit.value
        _fromUnit.value = _toUnit.value
        _toUnit.value = temp
    }

    fun setInputValue(value: String) {
        _inputValue.value = value
    }

    fun convert(value: Double): Double {
        return ConversionEngine.convert(value, fromUnit.value, toUnit.value)
    }

    fun getAllCategories(): List<UnitCategory> = UnitCategory.entries

    fun getUnitsForCategory(category: UnitCategory): List<ConversionUnit> {
        return ConversionUnit.unitsForCategory(category)
    }

    fun formatResult(value: Double, decimalPlaces: Int = 6): String {
        return ConversionEngine.formatResult(value, decimalPlaces)
    }
}
