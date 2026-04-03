package com.paperclip.tipcalculator

import android.app.Application
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.paperclip.tipcalculator.viewmodel.CalculatorViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.junit.MockitoJUnitRunner

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(MockitoJUnitRunner::class)
class CalculatorViewModelTest {

    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = UnconfinedTestDispatcher()

    @Mock
    private lateinit var tipApp: TipCalculatorApplication

    @Mock
    private lateinit var settingsRepository: com.paperclip.tipcalculator.data.SettingsRepository

    private lateinit var viewModel: CalculatorViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        `when`(tipApp.settingsRepository).thenReturn(settingsRepository)
        viewModel = CalculatorViewModel(tipApp)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `setBillAmount updates bill amount correctly`() {
        viewModel.setBillAmount("50.00")
        assertEquals("50.00", viewModel.state.value.billAmount)
    }

    @Test
    fun `setBillAmount filters non-numeric characters`() {
        viewModel.setBillAmount("50.00abc")
        // Only digits and decimal are kept
        assertEquals("50.00", viewModel.state.value.billAmount)
    }

    @Test
    fun `setBillAmount limits to two decimal places`() {
        viewModel.setBillAmount("50.12345")
        assertEquals("50.12", viewModel.state.value.billAmount)
    }

    @Test
    fun `setTipPercentage updates tip and recalculates`() {
        viewModel.setBillAmount("100.00")
        viewModel.setTipPercentage(0.20)
        
        assertEquals(0.20, viewModel.state.value.tipPercentage, 0.001)
        assertEquals(20.0, viewModel.state.value.tipAmount, 0.001)
        assertEquals(120.0, viewModel.state.value.totalAmount, 0.001)
    }

    @Test
    fun `setSplitCount splits total correctly`() {
        viewModel.setBillAmount("100.00")
        viewModel.setTipPercentage(0.20)
        viewModel.setSplitCount(4)
        
        assertEquals(4, viewModel.state.value.splitCount)
        assertEquals(30.0, viewModel.state.value.perPersonAmount, 0.001)
    }

    @Test
    fun `setSplitCount enforces minimum of 1`() {
        viewModel.setSplitCount(0)
        assertEquals(1, viewModel.state.value.splitCount)
    }

    @Test
    fun `setSplitCount enforces maximum of 4`() {
        viewModel.setSplitCount(10)
        assertEquals(4, viewModel.state.value.splitCount)
    }

    @Test
    fun `clearBill resets bill amount`() {
        viewModel.setBillAmount("100.00")
        viewModel.clearBill()
        
        assertEquals("", viewModel.state.value.billAmount)
        assertEquals(0.0, viewModel.state.value.tipAmount, 0.001)
        assertEquals(0.0, viewModel.state.value.totalAmount, 0.001)
    }

    @Test
    fun `tip calculation is correct for standard values`() {
        viewModel.setBillAmount("85.50")
        viewModel.setTipPercentage(0.18)
        
        assertEquals(15.39, viewModel.state.value.tipAmount, 0.01)
        assertEquals(100.89, viewModel.state.value.totalAmount, 0.01)
    }

    @Test
    fun `formatCurrency formats correctly`() {
        val formatted = viewModel.formatCurrency(1234.56)
        // Format will depend on locale, but should contain the amount
        assert(formatted.contains("1,234.56") || formatted.contains("1.234,56"))
    }

    @Test
    fun `formatPercentage formats correctly`() {
        assertEquals("18%", viewModel.formatPercentage(0.18))
        assertEquals("20%", viewModel.formatPercentage(0.20))
        assertEquals("10%", viewModel.formatPercentage(0.10))
    }
}
