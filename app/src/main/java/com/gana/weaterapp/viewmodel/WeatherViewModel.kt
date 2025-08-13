package com.gana.weaterapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.gana.weaterapp.model.WeatherData
import com.gana.weaterapp.repository.WeatherRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.launch

class WeatherViewModel(application: Application) : AndroidViewModel(application){

    var repository: WeatherRepository = WeatherRepository()
    val mutableLiveData: MutableLiveData<WeatherData> = MutableLiveData()
    val liveData: LiveData<WeatherData> = mutableLiveData


    fun getWeather(){
        viewModelScope.launch {
                repository.getWeather()
                    .flowOn(Dispatchers.IO)
                    .collect{
                        mutableLiveData.postValue(it)
                    }

        }
    }
}