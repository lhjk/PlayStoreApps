package com.tipcalculator.pro.domain.model

import org.junit.Assert.assertEquals
import org.junit.Test

class AppSettingsTest {

    @Test
    fun `default settings values are correct`() {
        val settings = AppSettings()

        assertEquals(18, settings.defaultTipPercentage)
        assertEquals("USD", settings.currencyCode)
        assertEquals(DarkMode.SYSTEM, settings.darkMode)
        assertEquals(RoundMode.NONE, settings.roundMode)
        assertEquals(listOf(10, 15, 18, 20, 25), settings.quickTipPresets)
    }

    @Test
    fun `USD returns dollar sign`() {
        val settings = AppSettings(currencyCode = "USD")
        assertEquals("$", settings.getCurrencySymbol())
    }

    @Test
    fun `EUR returns euro sign`() {
        val settings = AppSettings(currencyCode = "EUR")
        assertEquals("€", settings.getCurrencySymbol())
    }

    @Test
    fun `GBP returns pound sign`() {
        val settings = AppSettings(currencyCode = "GBP")
        assertEquals("£", settings.getCurrencySymbol())
    }

    @Test
    fun `JPY returns yen sign`() {
        val settings = AppSettings(currencyCode = "JPY")
        assertEquals("¥", settings.getCurrencySymbol())
    }

    @Test
    fun `CAD returns C dollar`() {
        val settings = AppSettings(currencyCode = "CAD")
        assertEquals("C$", settings.getCurrencySymbol())
    }

    @Test
    fun `AUD returns A dollar`() {
        val settings = AppSettings(currencyCode = "AUD")
        assertEquals("A$", settings.getCurrencySymbol())
    }

    @Test
    fun `CHF returns Fr`() {
        val settings = AppSettings(currencyCode = "CHF")
        assertEquals("Fr", settings.getCurrencySymbol())
    }

    @Test
    fun `INR returns rupee sign`() {
        val settings = AppSettings(currencyCode = "INR")
        assertEquals("₹", settings.getCurrencySymbol())
    }

    @Test
    fun `KRW returns won sign`() {
        val settings = AppSettings(currencyCode = "KRW")
        assertEquals("₩", settings.getCurrencySymbol())
    }

    @Test
    fun `BRL returns R dollar`() {
        val settings = AppSettings(currencyCode = "BRL")
        assertEquals("R$", settings.getCurrencySymbol())
    }

    @Test
    fun `unknown currency returns dollar sign`() {
        val settings = AppSettings(currencyCode = "XYZ")
        assertEquals("$", settings.getCurrencySymbol())
    }

    @Test
    fun `custom quick tip presets can be set`() {
        val customPresets = listOf(10, 12, 15, 18, 20, 22, 25)
        val settings = AppSettings(quickTipPresets = customPresets)

        assertEquals(customPresets, settings.quickTipPresets)
    }
}
