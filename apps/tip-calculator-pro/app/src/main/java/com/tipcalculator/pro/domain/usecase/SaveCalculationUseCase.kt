package com.tipcalculator.pro.domain.usecase

import com.tipcalculator.pro.domain.model.CalculationHistory
import com.tipcalculator.pro.domain.model.CalculationResult
import com.tipcalculator.pro.domain.model.toHistoryEntity
import com.tipcalculator.pro.domain.repository.CalculationRepository
import javax.inject.Inject

class SaveCalculationUseCase @Inject constructor(
    private val calculationRepository: CalculationRepository
) {
    suspend operator fun invoke(result: CalculationResult) {
        val history = result.toHistoryEntity()
        calculationRepository.saveCalculation(history)
    }
}