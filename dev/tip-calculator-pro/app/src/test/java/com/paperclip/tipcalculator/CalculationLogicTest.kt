package com.paperclip.tipcalculator

import org.junit.Assert.assertEquals
import org.junit.Test

class CalculationLogicTest {

    @Test
    fun `calculate tip for 100 bill at 15 percent`() {
        val bill = 100.0
        val tipPercent = 0.15
        val tip = bill * tipPercent
        val total = bill + tip
        
        assertEquals(15.0, tip, 0.001)
        assertEquals(115.0, total, 0.001)
    }

    @Test
    fun `calculate tip for 85_50 bill at 18 percent`() {
        val bill = 85.50
        val tipPercent = 0.18
        val tip = bill * tipPercent
        val total = bill + tip
        
        assertEquals(15.39, tip, 0.01)
        assertEquals(100.89, total, 0.01)
    }

    @Test
    fun `calculate per person with split`() {
        val bill = 120.0
        val tipPercent = 0.20
        val splitCount = 4
        
        val tip = bill * tipPercent
        val total = bill + tip
        val perPerson = total / splitCount
        
        assertEquals(24.0, tip, 0.001)
        assertEquals(144.0, total, 0.001)
        assertEquals(36.0, perPerson, 0.001)
    }

    @Test
    fun `calculate with zero bill`() {
        val bill = 0.0
        val tipPercent = 0.20
        
        val tip = bill * tipPercent
        val total = bill + tip
        
        assertEquals(0.0, tip, 0.001)
        assertEquals(0.0, total, 0.001)
    }

    @Test
    fun `calculate with custom percentage`() {
        val bill = 200.0
        val tipPercent = 0.22
        
        val tip = bill * tipPercent
        val total = bill + tip
        
        assertEquals(44.0, tip, 0.001)
        assertEquals(244.0, total, 0.001)
    }

    @Test
    fun `calculate with single person split`() {
        val bill = 75.0
        val tipPercent = 0.18
        val splitCount = 1
        
        val tip = bill * tipPercent
        val total = bill + tip
        val perPerson = total / splitCount
        
        assertEquals(13.5, tip, 0.001)
        assertEquals(88.5, total, 0.001)
        assertEquals(88.5, perPerson, 0.001)
    }

    @Test
    fun `calculate with maximum split of 4`() {
        val bill = 400.0
        val tipPercent = 0.15
        val splitCount = 4
        
        val tip = bill * tipPercent
        val total = bill + tip
        val perPerson = total / splitCount
        
        assertEquals(60.0, tip, 0.001)
        assertEquals(460.0, total, 0.001)
        assertEquals(115.0, perPerson, 0.001)
    }

    @Test
    fun `calculate with small amount`() {
        val bill = 5.0
        val tipPercent = 0.20
        
        val tip = bill * tipPercent
        val total = bill + tip
        
        assertEquals(1.0, tip, 0.001)
        assertEquals(6.0, total, 0.001)
    }

    @Test
    fun `calculate with large amount`() {
        val bill = 999.99
        val tipPercent = 0.25
        
        val tip = bill * tipPercent
        val total = bill + tip
        
        assertEquals(250.0, tip, 0.01)
        assertEquals(1249.99, total, 0.01)
    }
}
