package com.example.weatherapp.data.local


import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// This creates the actual local storage file
import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore("weather_prefs")

class WeatherPreferences(private val context: Context) {

    companion object {
        val TEMP_KEY = stringPreferencesKey("temperature")
        val CITY_KEY = stringPreferencesKey("city")
    }

    val temperature = context.dataStore.data.map {
        it[TEMP_KEY] ?: "--°C"
    }

    suspend fun saveWeather(city: String, temperature: String) {
        context.dataStore.edit {
            it[CITY_KEY] = city
            it[TEMP_KEY] = temperature
        }
    }
}