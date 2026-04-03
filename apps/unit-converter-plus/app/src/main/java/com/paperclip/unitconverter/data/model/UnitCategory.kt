package com.paperclip.unitconverter.data.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.paperclip.unitconverter.R

enum class UnitCategory(
    val id: String,
    @StringRes val nameRes: Int,
    @DrawableRes val iconRes: Int = R.drawable.ic_convert
) {
    LENGTH("length", R.string.category_length, R.drawable.ic_length),
    WEIGHT("weight", R.string.category_weight, R.drawable.ic_weight),
    TEMPERATURE("temperature", R.string.category_temperature, R.drawable.ic_temperature),
    VOLUME("volume", R.string.category_volume, R.drawable.ic_volume),
    AREA("area", R.string.category_area, R.drawable.ic_area),
    SPEED("speed", R.string.category_speed, R.drawable.ic_speed),
    TIME("time", R.string.category_time, R.drawable.ic_time),
    DATA("data", R.string.category_data, R.drawable.ic_data),
    CURRENCY("currency", R.string.category_currency, R.drawable.ic_currency),
    PRESSURE("pressure", R.string.category_pressure, R.drawable.ic_pressure),
    ENERGY("energy", R.string.category_energy, R.drawable.ic_energy),
    POWER("power", R.string.category_power, R.drawable.ic_power),
    ANGLE("angle", R.string.category_angle, R.drawable.ic_angle),
    FREQUENCY("frequency", R.string.category_frequency, R.drawable.ic_frequency),
    FUEL("fuel", R.string.category_fuel, R.drawable.ic_fuel);

    companion object {
        fun fromId(id: String): UnitCategory? = entries.find { it.id == id }
    }
}