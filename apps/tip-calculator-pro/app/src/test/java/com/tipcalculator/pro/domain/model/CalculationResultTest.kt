package com.tipcalculator.pro.domain.model

import org.junit.Assert.assertEquals
import org.junit.Test

class CalculationResultTest {

    @Test
    fun `calculation with 20 percent tip on 100 dollar bill`() {
        val bill = 100.0
        val tipPercent = 20
        val tipAmount = bill * tipPercent / 100
        val total = bill + tipAmount

        val result = CalculationResult(
            billAmount = bill,
            tipPercentage = tipPercent,
            tipAmount = tipAmount,
            totalAmount = total,
            currencySymbol = "$"
        )

        assertEquals(20.0, result.tipAmount, 0.01)
        assertEquals(120.0, result.totalAmount, 0.01)
        assertEquals("$20.00", result.formattedTipAmount)
        assertEquals("$120.00", result.formattedTotalAmount)
    }

    @Test
    fun `calculation with 15 percent tip on 50 dollar bill`() {
        val bill = 50.0
        val tipPercent = 15
        val tipAmount = bill * tipPercent / 100
        val total = bill + tipAmount

        val result = CalculationResult(
            billAmount = bill,
            tipPercentage = tipPercent,
            tipAmount = tipAmount,
            totalAmount = total,
            currencySymbol = "$"
        )

        assertEquals(7.5, result.tipAmount, 0.01)
        assertEquals(57.5, result.totalAmount, 0.01)
    }

    @Test
    fun `split calculation for 4 people`() {
        val result = CalculationResult(
            billAmount = 100.0,
            tipPercentage = 20,
            tipAmount = 20.0,
            totalAmount = 120.0,
            splitCount = 4,
            perPersonAmount = 30.0,
            currencySymbol = "$"
        )

        assertEquals(4, result.splitCount)
        assertEquals(30.0, result.perPersonAmount, 0.01)
        assertEquals("$30.00", result.formattedPerPersonAmount)
    }

    @Test
    fun `round up increases total to next whole number`() {
        val result = CalculationResult(
            billAmount = 50.0,
            tipPercentage = 18,
            tipAmount = 9.0,
            totalAmount = 59.0,
            currencySymbol = "$"
        )

        val rounded = result.roundUp()

        assertEquals(60.0, rounded.totalAmount, 0.01)
        assertEquals(10.0, rounded.tipAmount, 0.01)
    }

    @Test
    fun `round down decreases total to previous whole number`() {
        val result = CalculationResult(
            billAmount = 50.0,
            tipPercentage = 18,
            tipAmount = 9.0,
            totalAmount = 59.75,
            currencySymbol = "$"
        )

        val rounded = result.roundDown()

        assertEquals(59.0, rounded.totalAmount, 0.01)
        assertEquals(9.0, rounded.tipAmount, 0.01)
    }

    @Test
    fun `round down with negative tip adjustment`() {
        val result = CalculationResult(
            billAmount = 50.0,
            tipPercentage = 1,
            tipAmount = 0.5,
            totalAmount = 50.5,
            currencySymbol = "$"
        )

        val rounded = result.roundDown()

        assertEquals(50.0, rounded.totalAmount, 0.01)
        assertEquals(0.0, rounded.tipAmount, 0.01)
    }

    @Test
    fun `change split count updates per person amount`() {
        val result = CalculationResult(
            billAmount = 100.0,
            tipPercentage = 20,
            tipAmount = 20.0,
            totalAmount = 120.0,
            splitCount = 1,
            perPersonAmount = 120.0,
            currencySymbol = "$"
        )

        val splitResult = result.withSplit(3)

        assertEquals(3, splitResult.splitCount)
        assertEquals(40.0, splitResult.perPersonAmount, 0.01)
    }

    @Test
    fun `split count clamped to minimum 1`() {
        val result = CalculationResult(
            billAmount = 100.0,
            tipPercentage = 20,
            tipAmount = 20.0,
            totalAmount = 120.0,
            splitCount = 1,
            perPersonAmount = 120.0,
            currencySymbol = "$"
        )

        val splitResult = result.withSplit(0)

        assertEquals(1, splitResult.splitCount)
    }

    @Test
    fun `split count clamped to maximum 20`() {
        val result = CalculationResult(
            billAmount = 100.0,
            tipPercentage = 20,
            tipAmount = 20.0,
            totalAmount = 120.0,
            splitCount = 1,
            perPersonAmount = 120.0,
            currencySymbol = "$"
        )

        val splitResult = result.withSplit(25)

        assertEquals(20, splitResult.splitCount)
    }

    @Test
    fun `different currency symbols are used correctly`() {
        val usd = CalculationResult(
            billAmount = 100.0,
            tipPercentage = 20,
            tipAmount = 20.0,
            totalAmount = 120.0,
            currencySymbol = "$"
        )

        val eur = CalculationResult(
            billAmount = 100.0,
            tipPercentage = 20,
            tipAmount = 20.0,
            totalAmount = 120.0,
            currencySymbol = "€"
        )

        val gbp = CalculationResult(
            billAmount = 100.0,
            tipPercentage = 20,
            tipAmount = 20.0,
            totalAmount = 120.0,
            currencySymbol = "£"
        )

        assertEquals("$120.00", usd.formattedTotalAmount)
        assertEquals("€120.00", eur.formattedTotalAmount)
        assertEquals("£120.00", gbp.formattedTotalAmount)
    }
}
