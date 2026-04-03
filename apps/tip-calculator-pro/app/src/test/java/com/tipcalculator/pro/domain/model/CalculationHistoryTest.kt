package com.tipcalculator.pro.domain.model

import org.junit.Assert.assertEquals
import org.junit.Test

class CalculationHistoryTest {

    @Test
    fun `convert CalculationResult to CalculationHistory`() {
        val result = CalculationResult(
            billAmount = 100.0,
            tipPercentage = 20,
            tipAmount = 20.0,
            totalAmount = 120.0,
            splitCount = 2,
            perPersonAmount = 60.0,
            currencySymbol = "$"
        )

        val timestamp = 1234567890L
        val history = result.toHistoryEntity(timestamp = timestamp)

        assertEquals(0, history.id) // Default ID
        assertEquals(timestamp, history.timestamp)
        assertEquals(100.0, history.billAmount, 0.01)
        assertEquals(20, history.tipPercentage)
        assertEquals(20.0, history.tipAmount, 0.01)
        assertEquals(120.0, history.totalAmount, 0.01)
        assertEquals(2, history.splitCount)
        assertEquals(60.0, history.perPersonAmount, 0.01)
        assertEquals("$", history.currencySymbol)
    }

    @Test
    fun `convert with custom id`() {
        val result = CalculationResult(
            billAmount = 50.0,
            tipPercentage = 15,
            tipAmount = 7.5,
            totalAmount = 57.5,
            splitCount = 1,
            perPersonAmount = 57.5,
            currencySymbol = "€"
        )

        val history = result.toHistoryEntity(id = 42, timestamp = 999L)

        assertEquals(42, history.id)
        assertEquals(999L, history.timestamp)
        assertEquals("€", history.currencySymbol)
    }

    @Test
    fun `split bill conversion preserves per person amount`() {
        val result = CalculationResult(
            billAmount = 200.0,
            tipPercentage = 18,
            tipAmount = 36.0,
            totalAmount = 236.0,
            splitCount = 4,
            perPersonAmount = 59.0,
            currencySymbol = "£"
        )

        val history = result.toHistoryEntity()

        assertEquals(4, history.splitCount)
        assertEquals(59.0, history.perPersonAmount, 0.01)
    }
}
