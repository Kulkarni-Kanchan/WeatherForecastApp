package com.auspify.weatherapp.ui.screens

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.auspify.weatherapp.R
import com.auspify.weatherapp.ui.components.CitySearchBar
import com.auspify.weatherapp.ui.components.WeatherDashboard
import com.auspify.weatherapp.ui.components.backgroundForCondition
import com.auspify.weatherapp.viewmodel.WeatherUiState
import com.auspify.weatherapp.viewmodel.WeatherViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen(viewModel: WeatherViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsState()
    var query by remember { mutableStateOf("") }
    val backgroundRes = if (query.isBlank()) {
        R.drawable.basic
    } else when (val state = uiState) {
        is WeatherUiState.Success -> backgroundForCondition(state.weather.weather.firstOrNull()?.main)
        else -> R.drawable.basic
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Crossfade(targetState = backgroundRes, label = "weatherBackground") { res ->
            Image(
                painter = painterResource(id = res),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.35f),
                            Color.Black.copy(alpha = 0.55f)
                        )
                    )
                )
        )

        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = { Text("Weather Forecast", color = Color.White) },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Transparent,
                        titleContentColor = Color.White
                    )
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .padding(16.dp)
                    .fillMaxSize()
            ) {
                CitySearchBar(
                    query = query,
                    onQueryChange = { newValue ->
                        query = newValue
                        if (newValue.isBlank()) {
                            viewModel.resetToIdle()
                        }
                    },
                    onSearch = { viewModel.searchCity(query) }
                )

                Spacer(modifier = Modifier.height(24.dp))

                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    if (query.isBlank()) {
                        IdleState()
                    } else {
                        when (val state = uiState) {
                            is WeatherUiState.Idle -> IdleState()
                            is WeatherUiState.Loading -> LoadingState()
                            is WeatherUiState.Success -> WeatherDashboard(weather = state.weather)
                            is WeatherUiState.Error -> ErrorState(
                                message = state.message,
                                onRetry = { viewModel.retry() }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun IdleState() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(
            Icons.Default.WbSunny,
            contentDescription = null,
            modifier = Modifier.size(72.dp),
            tint = Color.White
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text("Search a city to see the current weather", textAlign = TextAlign.Center, color = Color.White)
    }
}

@Composable
private fun LoadingState() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        CircularProgressIndicator(color = Color.White)
        Spacer(modifier = Modifier.height(12.dp))
        Text("Fetching weather...", color = Color.White)
    }
}

@Composable
private fun ErrorState(message: String, onRetry: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(
            Icons.Default.CloudOff,
            contentDescription = null,
            modifier = Modifier.size(72.dp),
            tint = MaterialTheme.colorScheme.error
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(message, textAlign = TextAlign.Center, color = Color.White)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onRetry) { Text("Retry") }
    }
}