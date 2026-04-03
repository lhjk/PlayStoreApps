package com.tipcalculator.pro.domain.model

data class CalculationHistory(
    val id: Long = 0,
    val timestamp: Long,
    val billAmount: Double,
    val tipPercentage: Int,
    val tipAmount: Double,
    val totalAmount: Double,
    val splitCount: Int,
    val perPersonAmount: Double,
    val currencySymbol: String
)

fun CalculationResult.toHistoryEntity(id: Long = 0, timestamp: Long = System.currentTimeMillis()): CalculationHistory {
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