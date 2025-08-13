package com.gana.weaterapp.controller

import com.gana.weaterapp.model.WeatherData
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApiService {
    @GET("weather")
    suspend fun getWeather(@Query("q") city:String,@Query("appid") apiKey:String):WeatherData
}