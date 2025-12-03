package com.broilink.utils

import java.text.DecimalFormat
import kotlin.math.roundToInt

object NumberFormatter {

    fun formatTemperature(value: Float): String {
        return "%.1f".format(value)
    }

    fun formatHumidity(value: Float): String {
        return value.roundToInt().toString()
    }

    fun formatAmmonia(value: Float): String {
        return "%.0f".format(value)
    }

    fun format(value: Float, decimals: Int = 0): String {
        val pattern = if (decimals > 0) {
            "0.${"0".repeat(decimals)}"
        } else {
            "0"
        }
        return DecimalFormat(pattern).format(value)
    }
}

fun Float.toTemperatureString(): String = NumberFormatter.formatTemperature(this)
fun Float.toHumidityString(): String = NumberFormatter.formatHumidity(this)
fun Float.toAmmoniaString(): String = NumberFormatter.formatAmmonia(this)