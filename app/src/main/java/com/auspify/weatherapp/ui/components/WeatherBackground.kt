package com.auspify.weatherapp.ui.components

import androidx.annotation.DrawableRes
import com.auspify.weatherapp.R


@DrawableRes
fun backgroundForCondition(conditionMain: String?): Int {
    return when (conditionMain?.lowercase()) {
        "clear" -> R.drawable.bg_sunny
        "rain", "drizzle" -> R.drawable.bg_rainy
        "clouds", "thunderstorm", "snow", "mist", "fog", "haze", "smoke" -> R.drawable.bg_cloudy
        else -> R.drawable.basic
    }
}
