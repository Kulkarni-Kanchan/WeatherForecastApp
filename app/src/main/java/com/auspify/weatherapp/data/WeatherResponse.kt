package com.auspify.weatherapp.data

import com.google.gson.annotations.SerializedName


data class WeatherResponse(
    @SerializedName("name") val cityName: String,
    @SerializedName("sys") val sys: Sys,
    @SerializedName("main") val main: Main,
    @SerializedName("weather") val weather: List<WeatherCondition>,
    @SerializedName("wind") val wind: Wind,
    @SerializedName("dt") val timestamp: Long
)

data class Sys(
    @SerializedName("country") val country: String
)

data class Main(
    @SerializedName("temp") val temp: Double,
    @SerializedName("feels_like") val feelsLike: Double,
    @SerializedName("temp_min") val tempMin: Double,
    @SerializedName("temp_max") val tempMax: Double,
    @SerializedName("humidity") val humidity: Int,
    @SerializedName("pressure") val pressure: Int
)

data class WeatherCondition(
    @SerializedName("main") val main: String,
    @SerializedName("description") val description: String,
    @SerializedName("icon") val icon: String
)

data class Wind(
    @SerializedName("speed") val speed: Double
)
