package com.tipcalculator.pro.domain.repository

import com.tipcalculator.pro.domain.model.CalculationHistory
import kotlinx.coroutines.flow.Flow

interface CalculationRepository {
    suspend fun saveCalculation(history: CalculationHistory)
    fun getRecentCalculations(limit: Int = 50): Flow<List<CalculationHistory>>
    suspend fun clearHistory()
    suspend fun deleteCalculation(id: Long)
}