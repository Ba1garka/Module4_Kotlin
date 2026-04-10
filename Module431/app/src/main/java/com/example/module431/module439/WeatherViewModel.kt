package com.example.module43.module439

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.work.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class WeatherViewModel( private val application: Application ) : AndroidViewModel(application) {
    private val workManager = WorkManager.getInstance(application)
    private val cities = Cities.list

    private val _status = MutableStateFlow("Готов начать")
    val status: StateFlow<String> = _status

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading
    private val _cityProgress = MutableStateFlow<Map<String, Int>>(emptyMap())
    val cityProgress: StateFlow<Map<String, Int>> = _cityProgress

    private val _reportCities = MutableStateFlow<List<String>>(emptyList())
    val reportCities: StateFlow<List<String>> = _reportCities

    private val _reportTemps = MutableStateFlow<List<Double>>(emptyList())
    val reportTemps: StateFlow<List<Double>> = _reportTemps

    private val _averageTemp = MutableStateFlow(0.0)
    val averageTemp: StateFlow<Double> = _averageTemp

    fun getInfo() {
        _isLoading.value = true
        _status.value = "Загружаем погоду для ${cities.size} городов..."

        val cityWorkers = cities.map {  city -> OneTimeWorkRequestBuilder<WeatherWorker>()
                .setInputData(
                    Data.Builder()
                        .putString("city_name", city.name)
                        .putInt("city_id", city.id)
                        .build()
                )
                .addTag("city_worker")
                .build()
        }

        val finalWorker = OneTimeWorkRequestBuilder<FinalWorker>()
            .addTag("final_worker")
            .build()

        // запускаем все Workerы параллельно, потом финальный
        workManager.beginUniqueWork(
            "weather_collection",
            ExistingWorkPolicy.REPLACE,
            cityWorkers
        )
            .then(finalWorker)
            .enqueue()

        observeWork()
    }

    private fun observeWork() {
        viewModelScope.launch {
            // для отдельных карточек с прогрессом каждого города
            workManager.getWorkInfosByTagLiveData("city_worker")
                .observeForever { workInfos ->
                    val completed = workInfos.count { it.state == WorkInfo.State.SUCCEEDED }

                    val progressMap = mutableMapOf<String, Int>()
                    workInfos.forEach { workInfo ->
                        if (workInfo.state == WorkInfo.State.RUNNING) {
                            val city = workInfo.progress.getString("city")
                            val progress = workInfo.progress.getInt("progress", 0)
                            if (city != null) {
                                progressMap[city] = progress
                            }
                        } else if (workInfo.state == WorkInfo.State.SUCCEEDED) {
                            val city = workInfo.outputData.getString("city")
                            if (city != null) {
                                progressMap[city] = 100
                            }
                        }
                    }
                    _cityProgress.value = progressMap

                    _status.value = when {
                        completed == 0 -> "Загружаем погоду для ${cities.size} городов..."
                        completed < cities.size -> "Готово: $completed из ${cities.size} городов"
                        else -> "Все данные получены, формируем отчет..."
                    }
                }


            workManager.getWorkInfosForUniqueWorkLiveData("weather_collection")
                .observeForever { workInfos ->
                    val finalWork = workInfos.find { it.tags.contains("final_worker") }

                    if (finalWork?.state == WorkInfo.State.SUCCEEDED) {

                        val cities = finalWork.outputData.getStringArray("cities")?.toList() ?: emptyList()
                        val temps = finalWork.outputData.getDoubleArray("temperatures")?.toList() ?: emptyList()
                        val avgTemp = finalWork.outputData.getDouble("avg_temp", 0.0)

                        _reportCities.value = cities
                        _reportTemps.value = temps
                        _averageTemp.value = avgTemp

                        _status.value = "Отчет готов!"
                        _isLoading.value = false
                    }
                }
        }
    }
}