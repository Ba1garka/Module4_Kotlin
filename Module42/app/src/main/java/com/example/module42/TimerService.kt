package com.example.module42

import android.app.*
import android.content.Intent
import android.os.Build
import android.os.IBinder
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.core.app.NotificationCompat
import kotlinx.coroutines.*

class TimerService : Service() {

    companion object {
        private const val NOTIFICATION_ID = 200
        private const val CHANNEL_ID = "Test"
        private const val CHANNEL_NAME = "Name"
        var isRunning = false
    }

    private val serviceScope = CoroutineScope(Dispatchers.Main + Job())
    private var timerJob: Job? = null

    override fun onBind(intent: Intent?): IBinder? {
        return null
    }

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate() {
        super.onCreate()
        Log.d("RRR", "TimerService: onCreate()")
        val channel = NotificationChannel(CHANNEL_ID, CHANNEL_NAME,
            NotificationManager.IMPORTANCE_DEFAULT
        ).apply {
            description = "Channel for timer"
        }

        val manager = getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(channel)
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val seconds = intent?.getIntExtra("SECONDS", 0) ?: 0
        Log.d("RRR", "TimerService: onStartCommand(): seconds = $seconds")

        if (seconds > 0 && !isRunning) {
            startTimer(seconds)
        }

        return START_NOT_STICKY
    }

    private fun startTimer(seconds: Int) {
        isRunning = true

        timerJob = serviceScope.launch {
            try {
                delay(seconds * 1000L)

                showCompletionNotification(seconds) // показываем уведомление

                delay(6000) // время отображения сообщения

            } catch (e: CancellationException) {
                Log.d("RRR", "Timer was cancelled")
            } finally {
                stopSelf() // умираем
                isRunning = false
            }
        }
    }

    private fun showCompletionNotification(seconds: Int) {
        val notification = NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("Таймер завершён!")
            .setContentText("Прошло $seconds секунд. Время вышло!")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .build()

        startForeground(NOTIFICATION_ID, notification)
        stopForeground(false)
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("RRR", "TimerService: onDestroy()")
        timerJob?.cancel()
        serviceScope.cancel()
        isRunning = false
    }
}