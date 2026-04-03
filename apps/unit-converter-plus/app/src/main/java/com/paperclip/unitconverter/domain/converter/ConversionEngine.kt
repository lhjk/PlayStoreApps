package com.paperclip.unitconverter.domain.converter

import com.paperclip.unitconverter.data.model.ConversionUnit
import com.paperclip.unitconverter.data.model.UnitCategory
import kotlin.math.*

object ConversionEngine {

    private const val EPSILON = 1e-10

    fun convert(value: Double, from: ConversionUnit, to: ConversionUnit): Double {
        require(from.category == to.category) {
            "Cannot convert between different categories: ${from.category} and ${to.category}"
        }

        return when (from.category) {
            UnitCategory.TEMPERATURE -> convertTemperature(value, from, to)
            UnitCategory.FUEL -> convertFuelEconomy(value, from, to)
            UnitCategory.CURRENCY -> value * (to.getFactor() / from.getFactor())
            else -> value * (from.getFactor() / to.getFactor())
        }
    }

    private fun ConversionUnit.getFactor(): Double = when (this) {
        // Length (base: meter)
        is ConversionUnit.Millimeter -> 0.001
        is ConversionUnit.Centimeter -> 0.01
        is ConversionUnit.Meter -> 1.0
        is ConversionUnit.Kilometer -> 1000.0
        is ConversionUnit.Inch -> 0.0254
        is ConversionUnit.Foot -> 0.3048
        is ConversionUnit.Yard -> 0.9144
        is ConversionUnit.Mile -> 1609.344
        is ConversionUnit.NauticalMile -> 1852.0

        // Weight (base: gram)
        is ConversionUnit.Milligram -> 0.001
        is ConversionUnit.Gram -> 1.0
        is ConversionUnit.Kilogram -> 1000.0
        is ConversionUnit.MetricTon -> 1000000.0
        is ConversionUnit.Ounce -> 28.3495
        is ConversionUnit.Pound -> 453.592
        is ConversionUnit.Stone -> 6350.29

        // Volume (base: liter)
        is ConversionUnit.Milliliter -> 0.001
        is ConversionUnit.Liter -> 1.0
        is ConversionUnit.CubicMeter -> 1000.0
        is ConversionUnit.Teaspoon -> 0.00492892
        is ConversionUnit.Tablespoon -> 0.0147868
        is ConversionUnit.FluidOunce -> 0.0295735
        is ConversionUnit.Cup -> 0.236588
        is ConversionUnit.Pint -> 0.473176
        is ConversionUnit.Quart -> 0.946353
        is ConversionUnit.Gallon -> 3.78541

        // Area (base: square meter)
        is ConversionUnit.SquareMeter -> 1.0
        is ConversionUnit.SquareKilometer -> 1000000.0
        is ConversionUnit.SquareFoot -> 0.092903
        is ConversionUnit.SquareYard -> 0.836127
        is ConversionUnit.Acre -> 4046.86
        is ConversionUnit.Hectare -> 10000.0

        // Speed (base: meters per second)
        is ConversionUnit.MetersPerSecond -> 1.0
        is ConversionUnit.KilometersPerHour -> 0.277778
        is ConversionUnit.MilesPerHour -> 0.44704
        is ConversionUnit.Knots -> 0.514444

        // Time (base: second)
        is ConversionUnit.Millisecond -> 0.001
        is ConversionUnit.Second -> 1.0
        is ConversionUnit.Minute -> 60.0
        is ConversionUnit.Hour -> 3600.0
        is ConversionUnit.Day -> 86400.0
        is ConversionUnit.Week -> 604800.0
        is ConversionUnit.Month -> 2592000.0
        is ConversionUnit.Year -> 31536000.0

        // Data (base: bit)
        is ConversionUnit.Bit -> 1.0
        is ConversionUnit.Byte -> 8.0
        is ConversionUnit.Kilobyte -> 8192.0
        is ConversionUnit.Megabyte -> 8388608.0
        is ConversionUnit.Gigabyte -> 8589934592.0
        is ConversionUnit.Terabyte -> 8796093022208.0

        // Pressure (base: pascal)
        is ConversionUnit.Pascal -> 1.0
        is ConversionUnit.Kilopascal -> 1000.0
        is ConversionUnit.Bar -> 100000.0
        is ConversionUnit.Psi -> 6894.76
        is ConversionUnit.Atmosphere -> 101325.0

        // Energy (base: joule)
        is ConversionUnit.Joule -> 1.0
        is ConversionUnit.Kilojoule -> 1000.0
        is ConversionUnit.Calorie -> 4.184
        is ConversionUnit.Kilocalorie -> 4184.0
        is ConversionUnit.WattHour -> 3600.0
        is ConversionUnit.KilowattHour -> 3600000.0

        // Power (base: watt)
        is ConversionUnit.Watt -> 1.0
        is ConversionUnit.Kilowatt -> 1000.0
        is ConversionUnit.Megawatt -> 1000000.0
        is ConversionUnit.Horsepower -> 745.7

        // Angle (base: degree)
        is ConversionUnit.Degree -> 1.0
        is ConversionUnit.Radian -> 57.2958

        // Frequency (base: hertz)
        is ConversionUnit.Hertz -> 1.0
        is ConversionUnit.Kilohertz -> 1000.0
        is ConversionUnit.Megahertz -> 1000000.0
        is ConversionUnit.Gigahertz -> 1000000000.0

        else -> 1.0
    }

    private fun convertTemperature(value: Double, from: ConversionUnit, to: ConversionUnit): Double {
        val celsius = when (from) {
            is ConversionUnit.Celsius -> value
            is ConversionUnit.Fahrenheit -> (value - 32) * 5 / 9
            is ConversionUnit.Kelvin -> value - 273.15
            else -> value
        }

        return when (to) {
            is ConversionUnit.Celsius -> celsius
            is ConversionUnit.Fahrenheit -> celsius * 9 / 5 + 32
            is ConversionUnit.Kelvin -> celsius + 273.15
            else -> celsius
        }
    }

    private fun convertFuelEconomy(value: Double, from: ConversionUnit, to: ConversionUnit): Double {
        return when {
            from is ConversionUnit.Mpg && to is ConversionUnit.Kpl -> value * 0.425144
            from is ConversionUnit.Mpg && to is ConversionUnit.L100km -> 235.215 / value
            from is ConversionUnit.Kpl && to is ConversionUnit.Mpg -> value * 2.35215
            from is ConversionUnit.Kpl && to is ConversionUnit.L100km -> 100 / value
            from is ConversionUnit.L100km && to is ConversionUnit.Mpg -> 235.215 / value
            from is ConversionUnit.L100km && to is ConversionUnit.Kpl -> 100 / value
            else -> value
        }
    }

    fun formatResult(value: Double, decimalPlaces: Int = 6): String {
        if (value.isNaN() || value.isInfinite()) return "0"

        if (abs(value) < EPSILON) return "0"

        val formatted = String.format("%.${decimalPlaces}f", value)
            .trimEnd('0')
            .trimEnd('.')

        return formatted.ifEmpty { "0" }
    }
}
