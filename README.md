# Weather Forecast App (Auspify Task 3 – Medium)

An Android app that shows real-time weather for any city, built with **Kotlin**, **Jetpack Compose**, **Retrofit**, and **Gson**.

## ⚠️ Required setup: API key

This app uses the free [OpenWeatherMap Current Weather API](https://openweathermap.org/api). You need your own key:

1. Sign up at https://home.openweathermap.org/users/sign_up (free tier is enough).
2. Copy your API key from https://home.openweathermap.org/api_keys.
3. Add it one of two ways:
   - **Easiest**: open `app/build.gradle.kts` and replace `"YOUR_API_KEY_HERE"` in the `buildConfigField` line with your key.
   - **Safer** (keeps the key out of source control): add `weatherApiKey=YOUR_KEY_HERE` to your `local.properties` / pass `-PweatherApiKey=YOUR_KEY` to Gradle — the build already reads `project.findProperty("weatherApiKey")`.
4. New keys can take up to ~10–15 minutes to activate on OpenWeatherMap's side — if you get a 401 error right after signing up, wait a bit and retry.

Without a valid key, searches will fail with an "Invalid API key" message — that's the app's error handling working correctly (see Step 5 below), not a bug.

## How it maps to the task workflow

| Step | Where it lives |
|---|---|
| 1. Design a clean weather dashboard | `ui/screens/WeatherScreen.kt`, `ui/components/WeatherDashboard.kt`, `ui/components/CitySearchBar.kt` |
| 2. Integrate a weather API | `data/WeatherApi.kt` (Retrofit interface), `data/RetrofitInstance.kt` (OkHttp + Gson setup) |
| 3. Fetch weather data based on city name | `WeatherViewModel.searchCity()` → `WeatherRepository.fetchWeather()` |
| 4. Display temperature, humidity, and weather conditions | `WeatherDashboard.kt` — temp, feels-like, high/low, humidity, wind, pressure, condition icon |
| 5. Handle API errors and loading states | `WeatherUiState` sealed class (Idle / Loading / Success / Error) in `WeatherViewModel.kt`, rendered in `WeatherScreen.kt` with a retry button |

## Architecture

- **MVVM**: `WeatherViewModel` exposes a single `StateFlow<WeatherUiState>` — the screen is a pure function of that one state, so there's never a mismatch between a spinner and stale data.
- **Networking**: Retrofit + Gson (`data/WeatherResponse.kt` mirrors the OpenWeatherMap JSON shape field-for-field via `@SerializedName`), with an OkHttp logging interceptor for debugging requests.
- **Error handling**: `WeatherRepository` catches `HttpException` (404 city-not-found, 401 bad key, other HTTP errors), `IOException` (no internet), and falls back to a generic message for anything else — each maps to a distinct on-screen message.

## Key features implemented

- Search weather by city name
- Real-time temperature, feels-like, high/low
- Humidity, wind speed, pressure
- Weather condition with icon (sunny / cloudy / rain / snow / thunderstorm / mist)
- Loading spinner while fetching
- Error state with a human-readable message and a **Retry** button
- Last-searched city is remembered so Retry re-runs the same search

## Building it

1. Open the `WeatherForecastApp/` folder in Android Studio (Hedgehog or newer).
2. Add your API key (see above).
3. Let Gradle sync — it needs network access to pull Retrofit/OkHttp/Gson/Compose dependencies.
4. Run on an emulator or device with **minSdk 24+** and an internet connection.

## Testing notes (Step 5, functionality & performance)

Manual test pass, since this environment can't run an emulator:
- Search a valid city (e.g. "Pune") → confirm dashboard populates correctly.
- Search a nonsense string (e.g. "asdkjqwe") → confirm the 404 "City not found" message and Retry button appear.
- Turn off Wi-Fi/mobile data and search → confirm the "No internet connection" message appears.
- Temporarily break the API key → confirm the 401 "Invalid API key" message appears.
- Tap Retry after fixing the issue → confirm it re-runs the last search rather than requiring retyping.
- Search several cities back-to-back quickly → confirm old results don't flash before the new ones load (Loading state should always show first).
