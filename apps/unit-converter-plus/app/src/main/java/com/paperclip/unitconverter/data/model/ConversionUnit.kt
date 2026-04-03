package com.paperclip.unitconverter.data.model

import androidx.annotation.StringRes
import com.paperclip.unitconverter.R

sealed class ConversionUnit(
    val id: String,
    @StringRes val nameRes: Int,
    val symbol: String,
    val category: UnitCategory
) {
    // Length units (base: meter)
    object Millimeter : ConversionUnit("mm", R.string.unit_mm, "mm", UnitCategory.LENGTH)
    object Centimeter : ConversionUnit("cm", R.string.unit_cm, "cm", UnitCategory.LENGTH)
    object Meter : ConversionUnit("m", R.string.unit_m, "m", UnitCategory.LENGTH)
    object Kilometer : ConversionUnit("km", R.string.unit_km, "km", UnitCategory.LENGTH)
    object Inch : ConversionUnit("in", R.string.unit_in, "in", UnitCategory.LENGTH)
    object Foot : ConversionUnit("ft", R.string.unit_ft, "ft", UnitCategory.LENGTH)
    object Yard : ConversionUnit("yd", R.string.unit_yd, "yd", UnitCategory.LENGTH)
    object Mile : ConversionUnit("mi", R.string.unit_mi, "mi", UnitCategory.LENGTH)
    object NauticalMile : ConversionUnit("nmi", R.string.unit_nmi, "nmi", UnitCategory.LENGTH)

    // Weight units (base: gram)
    object Milligram : ConversionUnit("mg", R.string.unit_mg, "mg", UnitCategory.WEIGHT)
    object Gram : ConversionUnit("g", R.string.unit_g, "g", UnitCategory.WEIGHT)
    object Kilogram : ConversionUnit("kg", R.string.unit_kg, "kg", UnitCategory.WEIGHT)
    object MetricTon : ConversionUnit("t", R.string.unit_t, "t", UnitCategory.WEIGHT)
    object Ounce : ConversionUnit("oz", R.string.unit_oz, "oz", UnitCategory.WEIGHT)
    object Pound : ConversionUnit("lb", R.string.unit_lb, "lb", UnitCategory.WEIGHT)
    object Stone : ConversionUnit("st", R.string.unit_st, "st", UnitCategory.WEIGHT)

    // Temperature units
    object Celsius : ConversionUnit("c", R.string.unit_c, "°C", UnitCategory.TEMPERATURE)
    object Fahrenheit : ConversionUnit("f", R.string.unit_f, "°F", UnitCategory.TEMPERATURE)
    object Kelvin : ConversionUnit("k", R.string.unit_k, "K", UnitCategory.TEMPERATURE)

    // Volume units (base: liter)
    object Milliliter : ConversionUnit("ml", R.string.unit_ml, "ml", UnitCategory.VOLUME)
    object Liter : ConversionUnit("l", R.string.unit_l, "L", UnitCategory.VOLUME)
    object CubicMeter : ConversionUnit("m3", R.string.unit_m3, "m³", UnitCategory.VOLUME)
    object Teaspoon : ConversionUnit("tsp", R.string.unit_tsp, "tsp", UnitCategory.VOLUME)
    object Tablespoon : ConversionUnit("tbsp", R.string.unit_tbsp, "tbsp", UnitCategory.VOLUME)
    object FluidOunce : ConversionUnit("fl_oz", R.string.unit_fl_oz, "fl oz", UnitCategory.VOLUME)
    object Cup : ConversionUnit("cup", R.string.unit_cup, "cup", UnitCategory.VOLUME)
    object Pint : ConversionUnit("pt", R.string.unit_pt, "pt", UnitCategory.VOLUME)
    object Quart : ConversionUnit("qt", R.string.unit_qt, "qt", UnitCategory.VOLUME)
    object Gallon : ConversionUnit("gal", R.string.unit_gal, "gal", UnitCategory.VOLUME)

    // Area units (base: square meter)
    object SquareMeter : ConversionUnit("m2", R.string.unit_m2, "m²", UnitCategory.AREA)
    object SquareKilometer : ConversionUnit("km2", R.string.unit_km2, "km²", UnitCategory.AREA)
    object SquareFoot : ConversionUnit("sq_ft", R.string.unit_sq_ft, "sq ft", UnitCategory.AREA)
    object SquareYard : ConversionUnit("sq_yd", R.string.unit_sq_yd, "sq yd", UnitCategory.AREA)
    object Acre : ConversionUnit("ac", R.string.unit_ac, "ac", UnitCategory.AREA)
    object Hectare : ConversionUnit("ha", R.string.unit_ha, "ha", UnitCategory.AREA)

    // Speed units
    object MetersPerSecond : ConversionUnit("mps", R.string.unit_mps, "m/s", UnitCategory.SPEED)
    object KilometersPerHour : ConversionUnit("kmh", R.string.unit_kmh, "km/h", UnitCategory.SPEED)
    object MilesPerHour : ConversionUnit("mph", R.string.unit_mph, "mph", UnitCategory.SPEED)
    object Knots : ConversionUnit("knots", R.string.unit_knots, "kn", UnitCategory.SPEED)

    // Time units
    object Millisecond : ConversionUnit("ms", R.string.unit_ms, "ms", UnitCategory.TIME)
    object Second : ConversionUnit("s", R.string.unit_s, "s", UnitCategory.TIME)
    object Minute : ConversionUnit("min", R.string.unit_min, "min", UnitCategory.TIME)
    object Hour : ConversionUnit("h", R.string.unit_h, "h", UnitCategory.TIME)
    object Day : ConversionUnit("d", R.string.unit_d, "day", UnitCategory.TIME)
    object Week : ConversionUnit("wk", R.string.unit_wk, "wk", UnitCategory.TIME)
    object Month : ConversionUnit("mo", R.string.unit_mo, "mo", UnitCategory.TIME)
    object Year : ConversionUnit("yr", R.string.unit_yr, "yr", UnitCategory.TIME)

    // Data units
    object Bit : ConversionUnit("bit", R.string.unit_bit, "bit", UnitCategory.DATA)
    object Byte : ConversionUnit("byte", R.string.unit_byte, "B", UnitCategory.DATA)
    object Kilobyte : ConversionUnit("kb", R.string.unit_kb, "KB", UnitCategory.DATA)
    object Megabyte : ConversionUnit("mb", R.string.unit_mb, "MB", UnitCategory.DATA)
    object Gigabyte : ConversionUnit("gb", R.string.unit_gb, "GB", UnitCategory.DATA)
    object Terabyte : ConversionUnit("tb", R.string.unit_tb, "TB", UnitCategory.DATA)

    // Pressure units
    object Pascal : ConversionUnit("pa", R.string.unit_pa, "Pa", UnitCategory.PRESSURE)
    object Kilopascal : ConversionUnit("kpa", R.string.unit_kpa, "kPa", UnitCategory.PRESSURE)
    object Bar : ConversionUnit("bar", R.string.unit_bar, "bar", UnitCategory.PRESSURE)
    object Psi : ConversionUnit("psi", R.string.unit_psi, "psi", UnitCategory.PRESSURE)
    object Atmosphere : ConversionUnit("atm", R.string.unit_atm, "atm", UnitCategory.PRESSURE)

    // Energy units
    object Joule : ConversionUnit("j", R.string.unit_j, "J", UnitCategory.ENERGY)
    object Kilojoule : ConversionUnit("kj", R.string.unit_kj, "kJ", UnitCategory.ENERGY)
    object Calorie : ConversionUnit("cal", R.string.unit_cal, "cal", UnitCategory.ENERGY)
    object Kilocalorie : ConversionUnit("kcal", R.string.unit_kcal, "kcal", UnitCategory.ENERGY)
    object WattHour : ConversionUnit("wh", R.string.unit_wh, "Wh", UnitCategory.ENERGY)
    object KilowattHour : ConversionUnit("kwh", R.string.unit_kwh, "kWh", UnitCategory.ENERGY)

    // Power units
    object Watt : ConversionUnit("w", R.string.unit_w, "W", UnitCategory.POWER)
    object Kilowatt : ConversionUnit("kw", R.string.unit_kw, "kW", UnitCategory.POWER)
    object Megawatt : ConversionUnit("mw", R.string.unit_mw, "MW", UnitCategory.POWER)
    object Horsepower : ConversionUnit("hp", R.string.unit_hp, "hp", UnitCategory.POWER)

    // Angle units
    object Degree : ConversionUnit("deg", R.string.unit_deg, "°", UnitCategory.ANGLE)
    object Radian : ConversionUnit("rad", R.string.unit_rad, "rad", UnitCategory.ANGLE)

    // Frequency units
    object Hertz : ConversionUnit("hz", R.string.unit_hz, "Hz", UnitCategory.FREQUENCY)
    object Kilohertz : ConversionUnit("khz", R.string.unit_khz, "kHz", UnitCategory.FREQUENCY)
    object Megahertz : ConversionUnit("mhz", R.string.unit_mhz, "MHz", UnitCategory.FREQUENCY)
    object Gigahertz : ConversionUnit("ghz", R.string.unit_ghz, "GHz", UnitCategory.FREQUENCY)

    // Fuel economy units
    object Mpg : ConversionUnit("mpg", R.string.unit_mpg, "mpg", UnitCategory.FUEL)
    object Kpl : ConversionUnit("kpl", R.string.unit_kpl, "km/L", UnitCategory.FUEL)
    object L100km : ConversionUnit("l100km", R.string.unit_l100km, "L/100km", UnitCategory.FUEL)

    companion object {
        fun allUnits(): List<ConversionUnit> = listOf(
            // Length
            Millimeter, Centimeter, Meter, Kilometer, Inch, Foot, Yard, Mile, NauticalMile,
            // Weight
            Milligram, Gram, Kilogram, MetricTon, Ounce, Pound, Stone,
            // Temperature
            Celsius, Fahrenheit, Kelvin,
            // Volume
            Milliliter, Liter, CubicMeter, Teaspoon, Tablespoon, FluidOunce, Cup, Pint, Quart, Gallon,
            // Area
            SquareMeter, SquareKilometer, SquareFoot, SquareYard, Acre, Hectare,
            // Speed
            MetersPerSecond, KilometersPerHour, MilesPerHour, Knots,
            // Time
            Millisecond, Second, Minute, Hour, Day, Week, Month, Year,
            // Data
            Bit, Byte, Kilobyte, Megabyte, Gigabyte, Terabyte,
            // Pressure
            Pascal, Kilopascal, Bar, Psi, Atmosphere,
            // Energy
            Joule, Kilojoule, Calorie, Kilocalorie, WattHour, KilowattHour,
            // Power
            Watt, Kilowatt, Megawatt, Horsepower,
            // Angle
            Degree, Radian,
            // Frequency
            Hertz, Kilohertz, Megahertz, Gigahertz,
            // Fuel
            Mpg, Kpl, L100km
        )

        fun unitsForCategory(category: UnitCategory): List<ConversionUnit> =
            allUnits().filter { it.category == category }

        fun fromId(id: String): ConversionUnit? = allUnits().find { it.id == id }
    }
}