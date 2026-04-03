package com.tipcalculator.pro.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "calculation_history")
data class CalculationHistoryEntity(
    @PrimaryKey(autoGenerate = true)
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