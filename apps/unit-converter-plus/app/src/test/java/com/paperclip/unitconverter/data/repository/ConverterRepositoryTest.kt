package com.paperclip.unitconverter.data.repository

import com.paperclip.unitconverter.data.model.ConversionUnit
import com.paperclip.unitconverter.data.model.UnitCategory
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class ConverterRepositoryTest {

    private lateinit var repository: ConverterRepository

    @Before
    fun setup() {
        repository = ConverterRepository()
    }

    @Test
    fun `initial category is LENGTH`() = runTest {
        val category = repository.currentCategory.first()
        assertEquals(UnitCategory.LENGTH, category)
    }

    @Test
    fun `setCategory updates current category`() = runTest {
        repository.setCategory(UnitCategory.WEIGHT)
        val category = repository.currentCategory.first()
        assertEquals(UnitCategory.WEIGHT, category)
    }

    @Test
    fun `setCategory updates units to category defaults`() = runTest {
        repository.setCategory(UnitCategory.WEIGHT)
        val fromUnit = repository.fromUnit.first()
        val toUnit = repository.toUnit.first()
        
        assertEquals(UnitCategory.WEIGHT, fromUnit.category)
        assertEquals(UnitCategory.WEIGHT, toUnit.category)
    }

    @Test
    fun `setFromUnit updates from unit`() = runTest {
        repository.setFromUnit(ConversionUnit.Kilometer)
        val fromUnit = repository.fromUnit.first()
        assertEquals(ConversionUnit.Kilometer, fromUnit)
    }

    @Test
    fun `setToUnit updates to unit`() = runTest {
        repository.setToUnit(ConversionUnit.Mile)
        val toUnit = repository.toUnit.first()
        assertEquals(ConversionUnit.Mile, toUnit)
    }

    @Test
    fun `swapUnits exchanges from and to units`() = runTest {
        repository.setFromUnit(ConversionUnit.Meter)
        repository.setToUnit(ConversionUnit.Foot)
        
        repository.swapUnits()
        
        val fromUnit = repository.fromUnit.first()
        val toUnit = repository.toUnit.first()
        
        assertEquals(ConversionUnit.Foot, fromUnit)
        assertEquals(ConversionUnit.Meter, toUnit)
    }

    @Test
    fun `setInputValue updates input`() = runTest {
        repository.setInputValue("42.5")
        val input = repository.inputValue.first()
        assertEquals("42.5", input)
    }

    @Test
    fun `getAllCategories returns all unit categories`() {
        val categories = repository.getAllCategories()
        assertEquals(UnitCategory.entries.size, categories.size)
        assertTrue(categories.contains(UnitCategory.LENGTH))
        assertTrue(categories.contains(UnitCategory.WEIGHT))
        assertTrue(categories.contains(UnitCategory.TEMPERATURE))
    }

    @Test
    fun `getUnitsForCategory returns only units for that category`() {
        val units = repository.getUnitsForCategory(UnitCategory.TEMPERATURE)
        
        assertTrue(units.isNotEmpty())
        assertTrue(units.all { it.category == UnitCategory.TEMPERATURE })
        assertTrue(units.contains(ConversionUnit.Celsius))
        assertTrue(units.contains(ConversionUnit.Fahrenheit))
        assertTrue(units.contains(ConversionUnit.Kelvin))
    }

    @Test
    fun `convert calculates correct value`() {
        repository.setFromUnit(ConversionUnit.Meter)
        repository.setToUnit(ConversionUnit.Foot)
        
        val result = repository.convert(1.0)
        
        assertEquals(3.28084, result, 0.0001)
    }

    @Test
    fun `formatResult formats with correct decimal places`() {
        val result = repository.formatResult(3.14159265, 2)
        assertEquals("3.14", result)
    }

    @Test
    fun `formatResult truncates trailing zeros`() {
        val result = repository.formatResult(5.000000, 6)
        assertEquals("5", result)
    }
}
