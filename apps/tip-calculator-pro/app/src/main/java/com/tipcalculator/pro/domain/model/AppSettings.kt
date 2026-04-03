package com.tipcalculator.pro.domain.model

data class AppSettings(
    val defaultTipPercentage: Int = 18,
    val currencyCode: String = "USD",
    val darkMode: DarkMode = DarkMode.SYSTEM,
    val roundMode: RoundMode = RoundMode.NONE,
    val quickTipPresets: List<Int> = listOf(10, 15, 18, 20, 25)
)

enum class DarkMode {
    LIGHT, DARK, SYSTEM
}

enum class RoundMode {
    NONE, UP, DOWN, NEAREST
}

fun AppSettings.getCurrencySymbol(): String {
    return when (currencyCode) {
        "USD" -> "$"
        "EUR" -> "€"
        "GBP" -> "£"
        "JPY" -> "¥"
        "CAD" -> "C$"
        "AUD" -> "A$"
        "CHF" -> "Fr"
        "CNY" -> "¥"
        "INR" -> "₹"
        "KRW" -> "₩"
        "MXN" -> "$"
        "BRL" -> "R$"
        else -> "$"
    }
}