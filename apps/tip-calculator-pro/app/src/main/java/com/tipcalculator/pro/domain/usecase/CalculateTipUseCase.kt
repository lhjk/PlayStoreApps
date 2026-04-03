package com.tipcalculator.pro.domain.usecase

import com.tipcalculator.pro.domain.model.AppSettings
import com.tipcalculator.pro.domain.model.CalculationResult
import com.tipcalculator.pro.domain.model.RoundMode
import com.tipcalculator.pro.domain.model.getCurrencySymbol
import com.tipcalculator.pro.domain.model.roundDown
import com.tipcalculator.pro.domain.model.roundUp
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class CalculateTipUseCase @Inject constructor(
    private val settingsRepository: com.tipcalculator.pro.domain.repository.SettingsRepository
) {
    suspend operator fun invoke(
        billAmount: Double,
        tipPercentage: Int,
        splitCount: Int = 1
    ): CalculationResult {
        val settings = settingsRepository.getSettings().first()
        
        val tipAmount = billAmount * (tipPercentage / 100.0)
        val totalAmount = billAmount + tipAmount
        val perPersonAmount = totalAmount / splitCount.coerceAtLeast(1)
        
        val result = CalculationResult(
            billAmount = billAmount,
            tipPercentage = tipPercentage,
            tipAmount = tipAmount,
            totalAmount = totalAmount,
            splitCount = splitCount.coerceIn(1, 20),
            perPersonAmount = perPersonAmount,
            currencySymbol = settings.getCurrencySymbol()
        )
        
        return applyRounding(result, settings.roundMode)
    }
    
    private fun applyRounding(result: CalculationResult, roundMode: RoundMode): CalculationResult {
        return when (roundMode) {
            RoundMode.NONE -> result
            RoundMode.UP -> result.roundUp()
            RoundMode.DOWN -> result.roundDown()
            RoundMode.NEAREST -> {
                val nearestTotal = kotlin.math.round(result.totalAmount)
                val adjustedTip = kotlin.math.max(0.0, nearestTotal - result.billAmount)
                result.copy(
                    tipAmount = adjustedTip,
                    totalAmount = nearestTotal,
                    perPersonAmount = nearestTotal / result.splitCount
                )
            }
        }
    }
}