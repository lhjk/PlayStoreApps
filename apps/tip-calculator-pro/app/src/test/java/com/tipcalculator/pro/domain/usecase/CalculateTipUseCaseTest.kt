package com.tipcalculator.pro.domain.usecase

import com.tipcalculator.pro.domain.model.AppSettings
import com.tipcalculator.pro.domain.model.DarkMode
import com.tipcalculator.pro.domain.model.RoundMode
import com.tipcalculator.pro.domain.repository.SettingsRepository
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class CalculateTipUseCaseTest {

    private val mockSettingsRepository: SettingsRepository = mockk()

    @Test
    fun `calculate 15 percent tip on 100 dollar bill`() = runTest {
        every { mockSettingsRepository.getSettings() } returns flowOf(
            AppSettings(
                defaultTipPercentage = 15,
                currencyCode = "USD",
                darkMode = DarkMode.SYSTEM,
                roundMode = RoundMode.NONE
            )
        )

        val useCase = CalculateTipUseCase(mockSettingsRepository)
        val result = useCase(100.0, 15)

        assertEquals(15.0, result.tipAmount, 0.01)
        assertEquals(115.0, result.totalAmount, 0.01)
        assertEquals("$", result.currencySymbol)
    }

    @Test
    fun `calculate tip with 20 percent on 50 dollars`() = runTest {
        every { mockSettingsRepository.getSettings() } returns flowOf(
            AppSettings(roundMode = RoundMode.NONE, currencyCode = "USD")
        )

        val useCase = CalculateTipUseCase(mockSettingsRepository)
        val result = useCase(50.0, 20)

        assertEquals(10.0, result.tipAmount, 0.01)
        assertEquals(60.0, result.totalAmount, 0.01)
    }

    @Test
    fun `calculate tip with split bill`() = runTest {
        every { mockSettingsRepository.getSettings() } returns flowOf(
            AppSettings(roundMode = RoundMode.NONE, currencyCode = "USD")
        )

        val useCase = CalculateTipUseCase(mockSettingsRepository)
        val result = useCase(100.0, 20, 4)

        assertEquals(4, result.splitCount)
        assertEquals(30.0, result.perPersonAmount, 0.01)
    }

    @Test
    fun `calculate with euro currency`() = runTest {
        every { mockSettingsRepository.getSettings() } returns flowOf(
            AppSettings(roundMode = RoundMode.NONE, currencyCode = "EUR")
        )

        val useCase = CalculateTipUseCase(mockSettingsRepository)
        val result = useCase(100.0, 15)

        assertEquals("€", result.currencySymbol)
    }

    @Test
    fun `round mode up rounds total to ceiling`() = runTest {
        every { mockSettingsRepository.getSettings() } returns flowOf(
            AppSettings(roundMode = RoundMode.UP, currencyCode = "USD")
        )

        val useCase = CalculateTipUseCase(mockSettingsRepository)
        // Bill 50.75 + 18% tip (9.135) = 59.885
        val result = useCase(50.75, 18)

        assertEquals(60.0, result.totalAmount, 0.01)
    }

    @Test
    fun `round mode down rounds total to floor`() = runTest {
        every { mockSettingsRepository.getSettings() } returns flowOf(
            AppSettings(roundMode = RoundMode.DOWN, currencyCode = "USD")
        )

        val useCase = CalculateTipUseCase(mockSettingsRepository)
        // Bill 50.75 + 18% tip (9.135) = 59.885
        val result = useCase(50.75, 18)

        assertEquals(59.0, result.totalAmount, 0.01)
    }

    @Test
    fun `round mode nearest rounds to closest integer`() = runTest {
        every { mockSettingsRepository.getSettings() } returns flowOf(
            AppSettings(roundMode = RoundMode.NEAREST, currencyCode = "USD")
        )

        val useCase = CalculateTipUseCase(mockSettingsRepository)
        // Bill 50.75 + 18% tip (9.135) = 59.885 -> rounds to 60
        val result = useCase(50.75, 18)

        assertEquals(60.0, result.totalAmount, 0.01)
    }

    @Test
    fun `zero bill amount returns zero results`() = runTest {
        every { mockSettingsRepository.getSettings() } returns flowOf(
            AppSettings(roundMode = RoundMode.NONE, currencyCode = "USD")
        )

        val useCase = CalculateTipUseCase(mockSettingsRepository)
        val result = useCase(0.0, 20)

        assertEquals(0.0, result.tipAmount, 0.01)
        assertEquals(0.0, result.totalAmount, 0.01)
    }

    @Test
    fun `zero tip percentage returns no tip`() = runTest {
        every { mockSettingsRepository.getSettings() } returns flowOf(
            AppSettings(roundMode = RoundMode.NONE, currencyCode = "USD")
        )

        val useCase = CalculateTipUseCase(mockSettingsRepository)
        val result = useCase(100.0, 0)

        assertEquals(0.0, result.tipAmount, 0.01)
        assertEquals(100.0, result.totalAmount, 0.01)
    }

    @Test
    fun `split count minimum is 1`() = runTest {
        every { mockSettingsRepository.getSettings() } returns flowOf(
            AppSettings(roundMode = RoundMode.NONE, currencyCode = "USD")
        )

        val useCase = CalculateTipUseCase(mockSettingsRepository)
        val result = useCase(100.0, 20, 0)

        assertEquals(1, result.splitCount)
        assertEquals(120.0, result.perPersonAmount, 0.01)
    }

    @Test
    fun `split count maximum is 20`() = runTest {
        every { mockSettingsRepository.getSettings() } returns flowOf(
            AppSettings(roundMode = RoundMode.NONE, currencyCode = "USD")
        )

        val useCase = CalculateTipUseCase(mockSettingsRepository)
        val result = useCase(100.0, 20, 50)

        assertEquals(20, result.splitCount)
        assertEquals(6.0, result.perPersonAmount, 0.01)
    }
}
