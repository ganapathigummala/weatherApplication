package com.gana.weaterapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.gana.weaterapp.databinding.ActivityMainBinding
import com.gana.weaterapp.model.WeatherData
import com.gana.weaterapp.viewmodel.WeatherViewModel
import java.util.Objects.isNull

class MainActivity : AppCompatActivity() {
    lateinit var viewModel: WeatherViewModel
    private var weatherObserver: Observer<WeatherData>? = null
    lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initUi()
        setupObservers()
    }


    override fun onStart() {
        super.onStart()
        viewModel.getWeather()
    }
    fun initUi(){
        viewModel = ViewModelProvider(this).get(WeatherViewModel::class.java)
    }


    fun setupObservers(){
        if (isNull(weatherObserver)){
            weatherObserver = Observer{
                binding.txt.text = "${it.name}  ${ it.main.temp - 273.15}"
            }
            viewModel.liveData.observe(this, weatherObserver)
        }

    }

}


