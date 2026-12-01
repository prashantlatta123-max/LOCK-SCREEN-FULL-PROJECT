package com.sarotech.lockscreen.weather

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

data class WeatherSnapshot(val temperatureC: Double, val windKmh: Double, val weatherCode: Int)

class WeatherRepository {
    suspend fun fetch(latitude: Double, longitude: Double): Result<WeatherSnapshot> = withContext(Dispatchers.IO) {
        runCatching {
            val url = URL("https://api.open-meteo.com/v1/forecast?latitude=$latitude&longitude=$longitude&current=temperature_2m,wind_speed_10m,weather_code")
            val connection = (url.openConnection() as HttpURLConnection).apply {
                connectTimeout = 8000
                readTimeout = 8000
                requestMethod = "GET"
            }
            try {
                val json = JSONObject(connection.inputStream.bufferedReader().use { it.readText() })
                val current = json.getJSONObject("current")
                WeatherSnapshot(current.getDouble("temperature_2m"), current.getDouble("wind_speed_10m"), current.getInt("weather_code"))
            } finally { connection.disconnect() }
        }
    }
}
