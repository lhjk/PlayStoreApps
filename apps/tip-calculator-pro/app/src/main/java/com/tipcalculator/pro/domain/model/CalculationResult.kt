package com.tipcalculator.pro.domain.model

data class CalculationResult(
    val billAmount: Double,
    val tipPercentage: Int,
    val tipAmount: Double,
    val totalAmount: Double,
    val splitCount: Int = 1,
    val perPersonAmount: Double = totalAmount,
    val currencySymbol: String = "$"
) {
    val formattedBillAmount: String
        get() = "${currencySymbol}%.2f".format(billAmount)
    
    val formattedTipAmount: String
        get() = "${currencySymbol}%.2f".format(tipAmount)
    
    val formattedTotalAmount: String
        get() = "${currencySymbol}%.2f".format(totalAmount)
    
    val formattedPerPersonAmount: String
        get() = "${currencySymbol}%.2f".format(perPersonAmount)
}

fun CalculationResult.roundUp(): CalculationResult {
    val roundedTotal = kotlin.math.ceil(totalAmount)
    val roundedTip = roundedTotal - billAmount
    return this.copy(
        tipAmount = roundedTip,
        totalAmount = roundedTotal,
        perPersonAmount = roundedTotal / splitCount
    )
}

fun CalculationResult.roundDown(): CalculationResult {
    val roundedTotal = kotlin.math.floor(totalAmount)
    val roundedTip = kotlin.math.max(0.0, roundedTotal - billAmount)
    return this.copy(
        tipAmount = roundedTip,
        totalAmount = roundedTotal,
        perPersonAmount = roundedTotal / splitCount
    )
}

fun CalculationResult.withSplit(newSplitCount: Int): CalculationResult {
    return this.copy(
        splitCount = newSplitCount.coerceIn(1, 20),
        perPersonAmount = totalAmount / newSplitCount.coerceIn(1, 20)
    )
}