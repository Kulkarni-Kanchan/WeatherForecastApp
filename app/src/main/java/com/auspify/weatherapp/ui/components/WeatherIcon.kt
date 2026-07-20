package com.auspify.weatherapp.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Grain
import androidx.compose.material.icons.filled.Thunderstorm
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.filled.Water
import androidx.compose.ui.graphics.vector.ImageVector


fun weatherIconFor(conditionMain: String): ImageVector {
    return when (conditionMain.lowercase()) {
        "clear" -> Icons.Default.WbSunny
        "clouds" -> Icons.Default.Cloud
        "rain", "drizzle" -> Icons.Default.Water
        "thunderstorm" -> Icons.Default.Thunderstorm
        "snow" -> Icons.Default.AcUnit
        "mist", "fog", "haze", "smoke" -> Icons.Default.Grain
        else -> Icons.Default.Cloud
    }
}
