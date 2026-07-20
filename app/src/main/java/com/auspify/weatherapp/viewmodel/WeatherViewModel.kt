package com.auspify.weatherapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.auspify.weatherapp.BuildConfig
import com.auspify.weatherapp.data.RetrofitInstance
import com.auspify.weatherapp.data.WeatherRepository
import com.auspify.weatherapp.data.WeatherResponse
import com.auspify.weatherapp.data.WeatherResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


sealed class WeatherUiState {
    data object Idle : WeatherUiState()
    data object Loading : WeatherUiState()
    data class Success(val weather: WeatherResponse) : WeatherUiState()
    data class Error(val message: String) : WeatherUiState()
}

class WeatherViewModel : ViewModel() {

    private val repository = WeatherRepository(
        api = RetrofitInstance.api,
        apiKey = BuildConfig.WEATHER_API_KEY
    )

    private val _uiState = MutableStateFlow<WeatherUiState>(WeatherUiState.Idle)
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()

    private val _lastSearchedCity = MutableStateFlow<String?>(null)
    val lastSearchedCity: StateFlow<String?> = _lastSearchedCity.asStateFlow()

    fun searchCity(city: String) {
        if (city.isBlank()) return
        _lastSearchedCity.value = city.trim()
        _uiState.value = WeatherUiState.Loading

        viewModelScope.launch {
            when (val result = repository.fetchWeather(city.trim())) {
                is WeatherResult.Success -> _uiState.value = WeatherUiState.Success(result.data)
                is WeatherResult.Error -> _uiState.value = WeatherUiState.Error(result.message)
            }
        }
    }

    fun retry() {
        _lastSearchedCity.value?.let { searchCity(it) }
    }

    
    fun resetToIdle() {
        _uiState.value = WeatherUiState.Idle
        _lastSearchedCity.value = null
    }
}