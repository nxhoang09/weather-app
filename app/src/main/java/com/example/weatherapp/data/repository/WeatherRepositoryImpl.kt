package com.example.weatherapp.data.repository

import com.example.weatherapp.data.remote.WeatherApiService
import com.example.weatherapp.data.remote.WeatherResponse
import com.example.weatherapp.domain.repository.WeatherRepository
import javax.inject.Inject

class WeatherRepositoryImpl @Inject constructor(
    private val apiService: WeatherApiService
) : WeatherRepository {

    override suspend fun getWeather(cityName: String, apiKey: String): Result<WeatherResponse> {
        return try {
            val response = apiService.getWeatherByCity(cityName, apiKey)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Không tìm thấy thành phố!"))
            }
        } catch (e: Exception) {
            Result.failure(Exception("Lỗi kết nối: ${e.message}"))
        }
    }
}