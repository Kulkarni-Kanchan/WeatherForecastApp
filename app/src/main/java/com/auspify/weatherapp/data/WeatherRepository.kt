package com.auspify.weatherapp.data

import retrofit2.HttpException
import java.io.IOException


sealed class WeatherResult {
    data class Success(val data: WeatherResponse) : WeatherResult()
    data class Error(val message: String) : WeatherResult()
}

class WeatherRepository(private val api: WeatherApi, private val apiKey: String) {

    suspend fun fetchWeather(city: String): WeatherResult {
        return try {
            val response = api.getCurrentWeather(city = city, apiKey = apiKey)
            WeatherResult.Success(response)
        } catch (e: HttpException) {
            val message = when (e.code()) {
                404 -> "City not found. Check the spelling and try again."
                401 -> "Invalid API key. Add a valid OpenWeatherMap key in build.gradle."
                else -> "Server error (${e.code()}). Please try again."
            }
            WeatherResult.Error(message)
        } catch (e: IOException) {
            WeatherResult.Error("No internet connection. Check your network and try again.")
        } catch (e: Exception) {
            WeatherResult.Error("Something went wrong: ${e.localizedMessage ?: "unknown error"}")
        }
    }
}
