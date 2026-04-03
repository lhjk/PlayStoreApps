package com.tipcalculator.pro.data.repository

import com.tipcalculator.pro.data.local.CalculationHistoryDao
import com.tipcalculator.pro.data.local.entity.CalculationHistoryEntity
import com.tipcalculator.pro.domain.model.CalculationHistory
import com.tipcalculator.pro.domain.repository.CalculationRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CalculationRepositoryImpl @Inject constructor(
    private val calculationHistoryDao: CalculationHistoryDao
) : CalculationRepository {

    override suspend fun saveCalculation(history: CalculationHistory) {
        calculationHistoryDao.insert(history.toEntity())
    }

    override fun getRecentCalculations(limit: Int): Flow<List<CalculationHistory>> {
        return calculationHistoryDao.getRecentCalculations(limit)
            .map { entities -> entities.map { it.toDomain() } }
    }

    override suspend fun clearHistory() {
        calculationHistoryDao.clearAll()
    }

    override suspend fun deleteCalculation(id: Long) {
        calculationHistoryDao.deleteById(id)
    }

    private fun CalculationHistory.toEntity(): CalculationHistoryEntity {
        return CalculationHistoryEntity(
            id = id,
            timestamp = timestamp,
            billAmount = billAmount,
            tipPercentage = tipPercentage,
            tipAmount = tipAmount,
            totalAmount = totalAmount,
            splitCount = splitCount,
            perPersonAmount = perPersonAmount,
            currencySymbol = currencySymbol
        )
    }

    private fun CalculationHistoryEntity.toDomain(): CalculationHistory {
        return CalculationHistory(
            id = id,
            timestamp = timestamp,
            billAmount = billAmount,
            tipPercentage = tipPercentage,
            tipAmount = tipAmount,
            totalAmount = totalAmount,
            splitCount = splitCount,
            perPersonAmount = perPersonAmount,
            currencySymbol = currencySymbol
        )
    }
}
