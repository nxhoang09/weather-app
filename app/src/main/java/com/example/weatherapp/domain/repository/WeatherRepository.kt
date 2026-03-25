package com.example.weatherapp.domain.repository


import com.example.weatherapp.data.remote.WeatherResponse

interface WeatherRepository {
    suspend fun getWeather(cityName: String, apiKey: String): Result<WeatherResponse>
}