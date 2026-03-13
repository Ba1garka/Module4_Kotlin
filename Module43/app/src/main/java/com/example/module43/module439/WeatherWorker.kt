package com.example.module43.module439

import android.app.Notification
import android.content.Context
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.Message
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.work.CoroutineWorker
import androidx.work.Data
import androidx.work.ForegroundInfo
import androidx.work.WorkerParameters
import kotlinx.coroutines.delay

class WeatherWorker(context: Context, params: WorkerParameters) :
    CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        val cityName = inputData.getString("city_name") ?: "Неизвестно"

        for (i in 1..2) {
            delay(5000)
            val cities = Cities.list
            setForeground(getForegroundInfo("Загружаем погоду для ${cities.size} городов...", 0))
        }

        val totalTime = (8..12).random() * 1000L
        val steps = 10

        for (i in 1..steps) {
            delay(totalTime / steps)

            val progress = (i * 100) / steps
            setProgress(
                Data.Builder()
                    .putString("city", cityName) // на обзор по каждому городу
                    .putInt("progress", progress) // на обзор
                    .build()
            )

            setForeground(getForegroundInfo("Готово: $cityName в процессе...", progress))

            Log.d("WeatherWorker", "$cityName: загрузка $progress%")
        }

        val temp = when (cityName) {
            "Москва" -> 5.2
            "Лондон" -> 8.5
            "Нью-Йорк" -> 12.3
            "Токио" -> 15.7
            else -> 10.0
        }

        val output = Data.Builder()
            .putString("city_${cityName}", cityName) // для отчета
            .putDouble("temp_${cityName}", temp) // для отчета
            .build()

        return Result.success(output)
    }

    private fun getForegroundInfo(message: String, progress: Int): ForegroundInfo {
        val notification = createNotification(message, progress)

        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            ForegroundInfo(
                App.NOTIFICATION_ID,
                notification,
                ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE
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