package com.paperclip.unitconverter.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "currency_rates")
data class CurrencyRateEntity(
    @PrimaryKey
    val currencyCode: String,
    val rate: Double,
    val baseCurrency: String = "USD",
    val lastUpdated: Long = System.currentTimeMillis()
)
