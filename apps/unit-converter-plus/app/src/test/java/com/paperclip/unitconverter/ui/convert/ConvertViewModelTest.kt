package com.paperclip.unitconverter.ui.convert

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.paperclip.unitconverter.data.local.PreferencesDataSource
import com.paperclip.unitconverter.data.model.ConversionUnit
import com.paperclip.unitconverter.data.model.UnitCategory
import com.paperclip.unitconverter.data.repository.ConverterRepository
import com.paperclip.unitconverter.data.repository.CurrencyRepository
import com.paperclip.unitconverter.data.repository.FavoritesRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

@OptIn(ExperimentalCoroutinesApi::class)
class ConvertViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var converterRepository: ConverterRepository
    private lateinit var favoritesRepository: FavoritesRepository
    private lateinit var currencyRepository: CurrencyRepository
    private lateinit var preferencesDataSource: PreferencesDataSource
    private lateinit var viewModel: ConvertViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        converterRepository = mock()
        favoritesRepository = mock()
        currencyRepository = mock()
        preferencesDataSource = mock()

        whenever(converterRepository.currentCategory).thenReturn(MutableStateFlow(UnitCategory.LENGTH))
        whenever(converterRepository.fromUnit).thenReturn(MutableStateFlow(ConversionUnit.Meter))
        whenever(converterRepository.toUnit).thenReturn(MutableStateFlow(ConversionUnit.Foot))
        whenever(converterRepository.inputValue).thenReturn(MutableStateFlow("1"))
        whenever(preferencesDataSource.decimalPlaces).thenReturn(MutableStateFlow(6))
        whenever(converterRepository.getAllCategories()).thenReturn(UnitCategory.entries)
        whenever(converterRepository.getUnitsForCategory(UnitCategory.LENGTH)).thenReturn(
            listOf(ConversionUnit.Meter, ConversionUnit.Kilometer, ConversionUnit.Foot, ConversionUnit.Mile)
        )

        viewModel = ConvertViewModel(
            converterRepository,
            favoritesRepository,
            currencyRepository,
            preferencesDataSource
        )
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `setCategory calls repository`() {
        viewModel.setCategory(UnitCategory.WEIGHT)
        verify(converterRepository).setCategory(UnitCategory.WEIGHT)
    }

    @Test
    fun `setFromUnit calls repository`() {
        viewModel.setFromUnit(ConversionUnit.Kilometer)
        verify(converterRepository).setFromUnit(ConversionUnit.Kilometer)
    }

    @Test
    fun `setToUnit calls repository`() {
        viewModel.setToUnit(ConversionUnit.Mile)
        verify(converterRepository).setToUnit(ConversionUnit.Mile)
    }

    @Test
    fun `setInputValue calls repository`() {
        viewModel.setInputValue("42")
        verify(converterRepository).setInputValue("42")
    }

    @Test
    fun `swapUnits calls repository`() {
        viewModel.swapUnits()
        verify(converterRepository).swapUnits()
    }

    @Test
    fun `getAllCategories returns all categories`() {
        val categories = viewModel.categories
        assertEquals(UnitCategory.entries.size, categories.size)
    }

    @Test
    fun `getUnitsForCategory returns units for category`() {
        val units = viewModel.getUnitsForCategory(UnitCategory.LENGTH)
        assertTrue(units.isNotEmpty())
        assertTrue(units.all { it.category == UnitCategory.LENGTH })
    }

    @Test
    fun `conversionResult has initial value`() {
        // The conversionResult StateFlow should have an initial value of "0" due to lazy sharing
        val result = viewModel.conversionResult.value
        assertEquals("0", result)
    }
}
