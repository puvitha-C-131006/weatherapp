
package com.example.weatherapp

//import androidx.compose.runtime.mutableStateOf
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import kotlinx.coroutines.delay
//import kotlinx.coroutines.launch
//
//
//class WeatherViewModel : ViewModel() {
//
//    var temperature = mutableStateOf("--°C")
//        private set
//
//    var isLoading = mutableStateOf(false)
//        private set
//
//    fun refreshWeather() {
//        viewModelScope.launch {
//            isLoading.value = true
//            try {
//                val response = RetrofitClient.api.getWeather(
//                    city = "Chennai",
//                    apiKey = "dc06f9c46060d90a715d7b1f350ad181"
//                )
//                delay(3000)
//                temperature.value = "${response.main.temp}°C"
//            } catch (e: Exception) {
//                temperature.value = "Error"
//            } finally {
//                isLoading.value = false
//            }
//        }
//    }
//
//}
//import androidx.compose.runtime.mutableStateOf
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import com.example.weatherapp.data.local.WeatherPreferences
//import kotlinx.coroutines.delay
//import kotlinx.coroutines.launch
//
//class WeatherViewModel(
//    private val preferences: WeatherPreferences
//) : ViewModel() {
//
//    var temperature = mutableStateOf("--°C")
//        private set
//
//    var isLoading = mutableStateOf(false)
//        private set
//
//    init {
//        // 🔹 Load saved temperature when app starts
//        viewModelScope.launch {
//            preferences.temperature.collect { savedTemp ->
//                temperature.value = savedTemp
//            }
//        }
//    }
//
//    fun refreshWeather() {
//        viewModelScope.launch {
//            isLoading.value = true
//            try {
//                val response = RetrofitClient.api.getWeather(
//                    city = "Chennai",
//                    apiKey = "dc06f9c46060d90a715d7b1f350ad181"
//                )
//
//                delay(3000) // keep loader visible
//
//                val temp = "${response.main.temp}°C"
//                temperature.value = temp
//
//                // 🔹 Save temperature locally
//                preferences.saveWeather(
//                    city = "Chennai",
//                    temperature = temp
//                )
//
//            } catch (e: Exception) {
//                temperature.value = "Error"
//            } finally {
//                isLoading.value = false
//            }
//        }
//    }
//}
//import android.annotation.SuppressLint
//import android.content.Context
//import androidx.compose.runtime.mutableStateOf
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import com.example.weatherapp.data.local.WeatherPreferences
//import com.google.android.gms.location.LocationServices
//import kotlinx.coroutines.delay
//import kotlinx.coroutines.launch
//import android.location.Geocoder
//import java.util.Locale
//import java.text.SimpleDateFormat
//import java.util.Date
//
//
//class WeatherViewModel(
//    private val context: Context,
//    private val preferences: WeatherPreferences
//) : ViewModel() {
//    var permissionDenied = mutableStateOf(false)
//        private set
//    var cityName = mutableStateOf("Current Location")
//        private set
//    var temperature = mutableStateOf("--°C")
//        private set
//
//    var isLoading = mutableStateOf(false)
//        private set
//    var lastUpdated = mutableStateOf("")
//        private set
//
//    init {
//        // 🔹 Load saved temperature when app starts (local storage)
//        viewModelScope.launch {
//            preferences.temperature.collect { savedTemp ->
//                temperature.value = savedTemp
//            }
//
//        }
//        refreshWeatherWithCurrentLocation()
//    }
//    private fun getCityName(lat: Double, lon: Double): String {
//        return try {
//            val geocoder = Geocoder(context, Locale.getDefault())
//            val addresses = geocoder.getFromLocation(lat, lon, 1)
//            addresses?.firstOrNull()?.locality ?: "Unknown City"
//        } catch (e: Exception) {
//            "Unknown City"
//        }
//    }
//
//    // 🌍 Fetch weather using CURRENT LOCATION
//    @SuppressLint("MissingPermission")
//    fun refreshWeatherWithCurrentLocation() {
//        val fusedLocationClient =
//            LocationServices.getFusedLocationProviderClient(context)
//        permissionDenied.value=false
//        isLoading.value = true
//
//        fusedLocationClient.lastLocation.addOnSuccessListener { location ->
//            if (location != null) {
//                viewModelScope.launch {
//                    try {
//                        val response = RetrofitClient.api.getWeatherByLocation(
//                            lat = location.latitude,
//                            lon = location.longitude,
//                            apiKey = "dc06f9c46060d90a715d7b1f350ad181"
//                        )
//
//                        delay(3000) // keep loader visible
//
//                        val city = getCityName(location.latitude, location.longitude)
//                        val temp = "${response.main.temp}°C"
//
//                        cityName.value = city
//                        temperature.value = temp
//
//                        val time = SimpleDateFormat(
//                            "hh:mm a",
//                            Locale.getDefault()
//                        ).format(Date())
//
//                        lastUpdated.value = "Last updated: $time"
//
//                        preferences.saveWeather(
//                            city = city,
//                            temperature = temp
//                        )
//
//                    } catch (e: Exception) {
//                        temperature.value = "Error"
//                    } finally {
//                        isLoading.value = false
//                    }
//                }
//            } else {
//                permissionDenied.value = true
//                isLoading.value = false
//            }
//        }
//
//    }
//}
import android.annotation.SuppressLint
import android.content.Context
import android.location.Geocoder
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.data.local.WeatherPreferences
import com.google.android.gms.location.LocationServices
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class WeatherViewModel(
    private val context: Context,
    private val preferences: WeatherPreferences
) : ViewModel() {

    var cityName = mutableStateOf("Current Location")
        private set
    var temperature = mutableStateOf("--°C")
        private set
    var isLoading = mutableStateOf(false)
        private set
    var permissionDenied = mutableStateOf(false)
        private set
    var lastUpdated = mutableStateOf("")
        private set

    init {
        // Load cached temperature only
        viewModelScope.launch {
            preferences.temperature.collect {
                temperature.value = it
            }
        }
    }

    private fun getCityName(lat: Double, lon: Double): String {
        return try {
            val geocoder = Geocoder(context, Locale.getDefault())
            geocoder.getFromLocation(lat, lon, 1)
                ?.firstOrNull()?.locality ?: "Unknown City"
        } catch (e: Exception) {
            "Unknown City"
        }
    }

    @SuppressLint("MissingPermission")
    fun refreshWeatherWithCurrentLocation() {
        val fusedLocationClient =
            LocationServices.getFusedLocationProviderClient(context)

        permissionDenied.value = false
        isLoading.value = true

        fusedLocationClient.lastLocation
            .addOnSuccessListener { location ->
                if (location == null) {
                    permissionDenied.value = true
                    isLoading.value = false
                    return@addOnSuccessListener
                }

                viewModelScope.launch {
                    try {
                        val response = RetrofitClient.api.getWeatherByLocation(
                            lat = location.latitude,
                            lon = location.longitude,
                            apiKey = "dc06f9c46060d90a715d7b1f350ad181"
                        )

                        val city = getCityName(location.latitude, location.longitude)
                        val temp = "${response.main.temp}°C"

                        cityName.value = city
                        temperature.value = temp

                        val time = SimpleDateFormat(
                            "hh:mm a",
                            Locale.getDefault()
                        ).format(Date())

                        lastUpdated.value = "Last updated: $time"

                        preferences.saveWeather(city, temp)

                    } catch (e: Exception) {
                        temperature.value = "Error"
                    } finally {
                        isLoading.value = false
                    }
                }
            }
            .addOnFailureListener {
                permissionDenied.value = true
                isLoading.value = false
            }
    }
}