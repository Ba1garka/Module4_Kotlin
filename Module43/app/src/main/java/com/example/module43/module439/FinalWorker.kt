package com.example.module43.module439

import android.app.Notification
import android.content.Context
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.work.CoroutineWorker
import androidx.work.Data
import androidx.work.ForegroundInfo
import androidx.work.WorkerParameters
import kotlinx.coroutines.delay

class FinalWorker(context: Context, params: WorkerParameters) :
    CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {

        for (i in 1..10) {
            delay(1000)
            val progress = i * 10
            setForeground(getForegroundInfo("Все данные получены, формируем отчет...", progress))
        }

        val citiesList = mutableListOf<String>()
        val tempsList = mutableListOf<Double>()

        // проходим по каждым отдельным городам city_$index
        inputData.keyValueMap.forEach { (key, value) ->
            when {
                key.startsWith("city_") && value is String -> {
                    citiesList.add(value)
                }
                key.startsWith("temp_") && value is Double -> {
                    tempsList.add(value)
                }
            }
        }
        Log.d("FinalWorker", "Все ключи: ${inputData.keyValueMap.keys}")

        val sortedPairs = citiesList.zip(tempsList).sortedBy { it.first }
        val sortedCities = sortedPairs.map { it.first }
        val sortedTemps = sortedPairs.map { it.second }

        val avgTemp = if (sortedTemps.isNotEmpty()) { sortedTemps.average() } else { 0.0 }

        val outputData = Data.Builder()
            .putStringArray("cities", sortedCities.toTypedArray())
            .putDoubleArray("temperatures", sortedTemps.toDoubleArray())
            .putDouble("avg_temp", avgTemp)
            .build()

        for (i in 1..2) {
            delay(5000)
            val avgTempFormatted = "%.1f".format(avgTemp)
            setForeground(getForegroundInfo("Отчет готов! Средняя температура: $avgTempFormatted°C", 100))
        }

        Log.d("FinalWorker", "Полученные города: $sortedCities, $avgTemp")
        return Result.success(outputData)
    }

    private fun getForegroundInfo(message: String, progress: Int): ForegroundInfo {
        val notification = createNotification(message, progress)

        return if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.Q) {
            ForegroundInfo(
                App.NOTIFICATION_ID,
                notification,
                android.content.pm.ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE
            )
        } else {
            ForegroundInfo(App.NOTIFICATION_ID, notification)
        }
    }

    private fun createNotification(message: String, progress: Int): Notification {
        return NotificationCompat.Builder(applicationContext, App.CHANNEL_ID)
            .setContentTitle(message)
            .setContentText("Загрузка... $progress%")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setOngoing(true)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .setProgress(100, progress, false)
            .build()
    }
}