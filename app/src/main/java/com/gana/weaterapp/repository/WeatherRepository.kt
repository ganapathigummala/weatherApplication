package com.gana.weaterapp.repository

import com.gana.weaterapp.common.Constants
import com.gana.weaterapp.configuration.RetrofitConfiguration
import com.gana.weaterapp.controller.WeatherApiService
import com.gana.weaterapp.model.WeatherData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class WeatherRepository {

    val apiService:WeatherApiService = RetrofitConfiguration.getInstance().create(WeatherApiService::class.java)


    suspend fun getWeather(): Flow<WeatherData> = flow {
        emit(apiService.getWeather("BENGALURU", Constants.WEATHER_API_KEY))
    }

}