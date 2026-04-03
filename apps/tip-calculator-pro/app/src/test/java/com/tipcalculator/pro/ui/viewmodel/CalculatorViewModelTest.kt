package com.tipcalculator.pro.ui.viewmodel

import com.tipcalculator.pro.domain.model.AppSettings
import com.tipcalculator.pro.domain.model.DarkMode
import com.tipcalculator.pro.domain.model.RoundMode
import com.tipcalculator.pro.domain.repository.SettingsRepository
import com.tipcalculator.pro.domain.usecase.CalculateTipUseCase
import com.tipcalculator.pro.domain.usecase.SaveCalculationUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CalculatorViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var viewModel: CalculatorViewModel
    private val mockCalculateTipUseCase: CalculateTipUseCase = mockk(relaxed = true)
    private val mockSaveCalculationUseCase: SaveCalculationUseCase = mockk(relaxed = true)
    private val mockSettingsRepository: SettingsRepository = mockk()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        coEvery { mockSettingsRepository.getSettings() } returns flowOf(
            AppSettings(
                defaultTipPercentage = 18,
                currencyCode = "USD",
                darkMode = DarkMode.SYSTEM,
                roundMode = RoundMode.NONE
            )
        )
        viewModel = CalculatorViewModel(
            mockCalculateTipUseCase,
            mockSaveCalculationUseCase,
            mockSettingsRepository
        )
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial state uses default settings`() = runTest {
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertEquals(18, state.tipPercentage)
        assertEquals(1, state.splitCount)
        assertEquals(0.0, state.billAmount, 0.01)
    }

    @Test
    fun `updateBillAmount updates state`() = runTest {
        viewModel.updateBillAmount("100")
        advanceUntilIdle()

        assertEquals(100.0, viewModel.uiState.value.billAmount, 0.01)
    }

    @Test
    fun `updateBillAmount with invalid input sets to zero`() = runTest {
        viewModel.updateBillAmount("invalid")
        advanceUntilIdle()

        assertEquals(0.0, viewModel.uiState.value.billAmount, 0.01)
    }

    @Test
    fun `updateTipPercentage updates state`() = runTest {
        viewModel.updateTipPercentage(20)
        advanceUntilIdle()

        assertEquals(20, viewModel.uiState.value.tipPercentage)
    }

    @Test
    fun `incrementSplit increases split count`() = runTest {
        viewModel.incrementSplit()
        advanceUntilIdle()

        assertEquals(2, viewModel.uiState.value.splitCount)
    }

    @Test
    fun `incrementSplit caps at 20`() = runTest {
        repeat(25) { viewModel.incrementSplit() }
        advanceUntilIdle()

        assertEquals(20, viewModel.uiState.value.splitCount)
    }

    @Test
    fun `decrementSplit decreases split count`() = runTest {
        viewModel.updateSplitCount(5)
        advanceUntilIdle()

        viewModel.decrementSplit()
        advanceUntilIdle()

        assertEquals(4, viewModel.uiState.value.splitCount)
    }

    @Test
    fun `decrementSplit stops at 1`() = runTest {
        viewModel.decrementSplit()
        advanceUntilIdle()

        assertEquals(1, viewModel.uiState.value.splitCount)
    }

    @Test
    fun `updateSplitCount clamps values`() = runTest {
        viewModel.updateSplitCount(0)
        advanceUntilIdle()
        assertEquals(1, viewModel.uiState.value.splitCount)

        viewModel.updateSplitCount(50)
        advanceUntilIdle()
        assertEquals(20, viewModel.uiState.value.splitCount)
    }

    @Test
    fun `calculation performed when bill amount is positive`() = runTest {
        viewModel.updateBillAmount("100")
        advanceUntilIdle()

        coVerify { mockCalculateTipUseCase.invoke(100.0, 18, 1) }
    }

    @Test
    fun `saveCalculation calls save use case`() = runTest {
        viewModel.updateBillAmount("100")
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertNotNull(state.calculationResult)

        viewModel.saveCalculation()
        advanceUntilIdle()

        coVerify { mockSaveCalculationUseCase.invoke(any()) }
    }

    @Test
    fun `zero bill amount clears calculation result`() = runTest {
        viewModel.updateBillAmount("100")
        advanceUntilIdle()
        assertNotNull(viewModel.uiState.value.calculationResult)

        viewModel.updateBillAmount("0")
        advanceUntilIdle()
        assertNull(viewModel.uiState.value.calculationResult)
    }
}
