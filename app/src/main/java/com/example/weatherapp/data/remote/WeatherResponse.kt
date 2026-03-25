package com.example.weatherapp.data.remote


data class WeatherResponse(
    val name: String,
    val main: MainDetails,
    val weather: List<WeatherDescription>
)

data class MainDetails(
    val temp: Double,
    val humidity: Int
)

data class WeatherDescription(
    val description: String,
    val icon: String
)