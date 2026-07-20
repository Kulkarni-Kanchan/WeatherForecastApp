package com.auspify.weatherapp.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.auspify.weatherapp.data.WeatherResponse
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.roundToInt

@Composable
fun WeatherDashboard(weather: WeatherResponse, modifier: Modifier = Modifier) {
    val condition = weather.weather.firstOrNull()

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.Black.copy(alpha = 0.25f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "${weather.cityName}, ${weather.sys.country}",
                style = MaterialTheme.typography.titleLarge,
                color = Color.White
            )
            Text(
                text = "Updated " + SimpleDateFormat("h:mm a", Locale.getDefault()).format(Date(weather.timestamp * 1000)),
                style = MaterialTheme.typography.labelSmall,
                color = Color.White.copy(alpha = 0.8f)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Icon(
                imageVector = weatherIconFor(condition?.main ?: ""),
                contentDescription = condition?.description,
                modifier = Modifier.size(96.dp),
                tint = Color.White
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "${weather.main.temp.roundToInt()}°C",
                style = MaterialTheme.typography.displayMedium,
                color = Color.White
            )
            Text(
                text = condition?.description?.replaceFirstChar { it.uppercase() } ?: "Unknown",
                style = MaterialTheme.typography.titleMedium,
                color = Color.White
            )
            Text(
                text = "Feels like ${weather.main.feelsLike.roundToInt()}°C · H: ${weather.main.tempMax.roundToInt()}° L: ${weather.main.tempMin.roundToInt()}°",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.9f)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                DetailStat(
                    icon = Icons.Default.WaterDrop,
                    label = "Humidity",
                    value = "${weather.main.humidity}%",
                    modifier = Modifier.weight(1f)
                )
                DetailStat(
                    icon = Icons.Default.Air,
                    label = "Wind",
                    value = "${weather.wind.speed} m/s",
                    modifier = Modifier.weight(1f)
                )
                DetailStat(
                    icon = Icons.Default.Thermostat,
                    label = "Pressure",
                    value = "${weather.main.pressure} hPa",
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun DetailStat(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.18f))
    ) {
        Column(
            modifier = Modifier
                .padding(horizontal = 8.dp, vertical = 12.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, contentDescription = label, modifier = Modifier.size(22.dp), tint = Color.White)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = value, fontWeight = FontWeight.SemiBold, style = MaterialTheme.typography.bodyMedium, color = Color.White)
            Text(text = label, style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.85f))
        }
    }
}