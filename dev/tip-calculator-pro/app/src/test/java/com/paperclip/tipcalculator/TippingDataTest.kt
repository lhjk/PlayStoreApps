package com.paperclip.tipcalculator

import com.paperclip.tipcalculator.data.TippingData
import org.junit.Assert.*
import org.junit.Test

class TippingDataTest {

    @Test
    fun `countries list contains 5 countries`() {
        assertEquals(5, TippingData.countries.size)
    }

    @Test
    fun `all required countries are present`() {
        val countryCodes = TippingData.countries.map { it.countryCode }
        assertTrue(countryCodes.contains("US"))
        assertTrue(countryCodes.contains("GB"))
        assertTrue(countryCodes.contains("CA"))
        assertTrue(countryCodes.contains("AU"))
        assertTrue(countryCodes.contains("JP"))
    }

    @Test
    fun `getCountryByCode returns correct country`() {
        val us = TippingData.getCountryByCode("US")
        assertNotNull(us)
        assertEquals("United States", us?.countryName)
        assertEquals("USD", us?.currency)
    }

    @Test
    fun `getCountryByCode returns null for invalid code`() {
        val invalid = TippingData.getCountryByCode("XX")
        assertNull(invalid)
    }

    @Test
    fun `US tipping info is correct`() {
        val us = TippingData.getCountryByCode("US")!!
        
        assertEquals("15-20%", us.standardTip)
        assertTrue(us.restaurantTip.contains("15-20%"))
        assertTrue(us.taxiTip.contains("10-15%"))
        assertTrue(us.notes.contains("expected"))
    }

    @Test
    fun `Japan tipping info indicates no tipping`() {
        val japan = TippingData.getCountryByCode("JP")!!
        
        assertEquals("Not expected", japan.standardTip)
        assertTrue(japan.notes.contains("rude") || japan.notes.contains("not expected"))
    }

    @Test
    fun `Australia tipping info indicates optional`() {
        val australia = TippingData.getCountryByCode("AU")!!
        
        assertEquals("Optional", australia.standardTip)
        assertTrue(australia.notes.contains("living wages"))
    }

    @Test
    fun `all countries have required fields`() {
        TippingData.countries.forEach { country ->
            assertNotNull(country.countryCode)
            assertNotNull(country.countryName)
            assertNotNull(country.currency)
            assertNotNull(country.standardTip)
            assertNotNull(country.restaurantTip)
            assertNotNull(country.taxiTip)
            assertNotNull(country.hotelTip)
            assertNotNull(country.notes)
            
            // All fields should be non-empty
            assertTrue(country.countryCode.isNotBlank())
            assertTrue(country.countryName.isNotBlank())
            assertTrue(country.currency.isNotBlank())
        }
    }
}
