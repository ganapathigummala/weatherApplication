package com.gana.weaterapp.configuration

import com.gana.weaterapp.common.Constants
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.Objects.isNull

object RetrofitConfiguration {

    private lateinit var retrofit: Retrofit

    fun getInstance():Retrofit{

            val okHttpClient: OkHttpClient = OkHttpClient.Builder()
                .build()
            retrofit = Retrofit.Builder()
                .client(okHttpClient)
                .addConverterFactory(GsonConverterFactory.create())
                .baseUrl(Constants.WEATHER_API_URL)
                .build()

        return retrofit
    }
}