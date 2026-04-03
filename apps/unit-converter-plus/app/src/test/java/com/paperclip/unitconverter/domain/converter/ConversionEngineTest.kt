package com.paperclip.unitconverter.domain.converter

import com.paperclip.unitconverter.data.model.ConversionUnit
import org.junit.Assert.assertEquals
import org.junit.Test

class ConversionEngineTest {

    @Test
    fun `convert length - meters to feet`() {
        val result = ConversionEngine.convert(1.0, ConversionUnit.Meter, ConversionUnit.Foot)
        assertEquals(3.28084, result, 0.0001)
    }

    @Test
    fun `convert length - kilometers to miles`() {
        val result = ConversionEngine.convert(1.0, ConversionUnit.Kilometer, ConversionUnit.Mile)
        assertEquals(0.621371, result, 0.0001)
    }

    @Test
    fun `convert length - feet to meters`() {
        val result = ConversionEngine.convert(3.28084, ConversionUnit.Foot, ConversionUnit.Meter)
        assertEquals(1.0, result, 0.001)
    }

    @Test
    fun `convert weight - kilograms to pounds`() {
        val result = ConversionEngine.convert(1.0, ConversionUnit.Kilogram, ConversionUnit.Pound)
        assertEquals(2.20462, result, 0.0001)
    }

    @Test
    fun `convert weight - grams to ounces`() {
        val result = ConversionEngine.convert(28.3495, ConversionUnit.Gram, ConversionUnit.Ounce)
        assertEquals(1.0, result, 0.001)
    }

    @Test
    fun `convert temperature - celsius to fahrenheit`() {
        val result = ConversionEngine.convert(0.0, ConversionUnit.Celsius, ConversionUnit.Fahrenheit)
        assertEquals(32.0, result, 0.001)
    }

    @Test
    fun `convert temperature - fahrenheit to celsius`() {
        val result = ConversionEngine.convert(32.0, ConversionUnit.Fahrenheit, ConversionUnit.Celsius)
        assertEquals(0.0, result, 0.001)
    }

    @Test
    fun `convert temperature - celsius to kelvin`() {
        val result = ConversionEngine.convert(0.0, ConversionUnit.Celsius, ConversionUnit.Kelvin)
        assertEquals(273.15, result, 0.001)
    }

    @Test
    fun `convert temperature - boiling point celsius to fahrenheit`() {
        val result = ConversionEngine.convert(100.0, ConversionUnit.Celsius, ConversionUnit.Fahrenheit)
        assertEquals(212.0, result, 0.001)
    }

    @Test
    fun `convert volume - liters to gallons`() {
        val result = ConversionEngine.convert(3.78541, ConversionUnit.Liter, ConversionUnit.Gallon)
        assertEquals(1.0, result, 0.001)
    }

    @Test
    fun `convert volume - cups to milliliters`() {
        val result = ConversionEngine.convert(1.0, ConversionUnit.Cup, ConversionUnit.Milliliter)
        assertEquals(236.588, result, 0.001)
    }

    @Test
    fun `convert speed - kmh to mph`() {
        val result = ConversionEngine.convert(100.0, ConversionUnit.KilometersPerHour, ConversionUnit.MilesPerHour)
        assertEquals(62.137, result, 0.001)
    }

    @Test
    fun `convert time - hours to minutes`() {
        val result = ConversionEngine.convert(1.0, ConversionUnit.Hour, ConversionUnit.Minute)
        assertEquals(60.0, result, 0.001)
    }

    @Test
    fun `convert time - days to seconds`() {
        val result = ConversionEngine.convert(1.0, ConversionUnit.Day, ConversionUnit.Second)
        assertEquals(86400.0, result, 0.001)
    }

    @Test
    fun `convert data - megabytes to bytes`() {
        val result = ConversionEngine.convert(1.0, ConversionUnit.Megabyte, ConversionUnit.Byte)
        assertEquals(1048576.0, result, 0.001)
    }

    @Test
    fun `convert pressure - pascal to bar`() {
        val result = ConversionEngine.convert(100000.0, ConversionUnit.Pascal, ConversionUnit.Bar)
        assertEquals(1.0, result, 0.001)
    }

    @Test
    fun `convert energy - joule to calorie`() {
        val result = ConversionEngine.convert(4.184, ConversionUnit.Joule, ConversionUnit.Calorie)
        assertEquals(1.0, result, 0.001)
    }

    @Test
    fun `convert power - kilowatt to watt`() {
        val result = ConversionEngine.convert(1.0, ConversionUnit.Kilowatt, ConversionUnit.Watt)
        assertEquals(1000.0, result, 0.001)
    }

    @Test
    fun `convert angle - degree to radian`() {
        val result = ConversionEngine.convert(57.2958, ConversionUnit.Degree, ConversionUnit.Radian)
        assertEquals(1.0, result, 0.01)
    }

    @Test
    fun `convert frequency - ghz to hz`() {
        val result = ConversionEngine.convert(1.0, ConversionUnit.Gigahertz, ConversionUnit.Hertz)
        assertEquals(1000000000.0, result, 0.001)
    }

    @Test
    fun `convert fuel - mpg to kpl`() {
        val result = ConversionEngine.convert(23.52, ConversionUnit.Mpg, ConversionUnit.Kpl)
        assertEquals(10.0, result, 0.1)
    }

    @Test
    fun `convert fuel - l100km to kpl`() {
        val result = ConversionEngine.convert(10.0, ConversionUnit.L100km, ConversionUnit.Kpl)
        assertEquals(10.0, result, 0.001)
    }

    @Test
    fun `convert same unit returns same value`() {
        val result = ConversionEngine.convert(42.0, ConversionUnit.Meter, ConversionUnit.Meter)
        assertEquals(42.0, result, 0.0001)
    }

    @Test
    fun `format result - simple number`() {
        val result = ConversionEngine.formatResult(42.0, 6)
        assertEquals("42", result)
    }

    @Test
    fun `format result - trims trailing zeros`() {
        val result = ConversionEngine.formatResult(3.500000, 6)
        assertEquals("3.5", result)
    }

    @Test
    fun `format result - handles very small numbers`() {
        val result = ConversionEngine.formatResult(0.000001, 6)
        assertEquals("0.000001", result)
    }

    @Test
    fun `format result - zero value`() {
        val result = ConversionEngine.formatResult(0.0, 6)
        assertEquals("0", result)
    }

    @Test
    fun `format result - negative number`() {
        val result = ConversionEngine.formatResult(-273.15, 2)
        assertEquals("-273.15", result)
    }
}
