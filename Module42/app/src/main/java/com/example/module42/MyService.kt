package com.example.module42

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Intent
import android.os.Build
import android.os.IBinder
import androidx.annotation.RequiresApi
import androidx.core.app.NotificationCompat
import kotlinx.coroutines.*

class MyService : Service() {

    companion object {
        private const val SERVICE_ID = 100
        private const val CHANNEL_ID = "Test"
        private const val CHANNEL_NAME = "Name"

        var currentSeconds = 0
        var isRunning = false
    }

    private val scope = CoroutineScope(Dispatchers.Main)
    private var timerJob: Job? = null

    override fun onBind(intent: Intent?): IBinder {
        TODO("Not yet implemented")
    }

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate() {
        super.onCreate()
        val channel = NotificationChannel(CHANNEL_ID, CHANNEL_NAME,
            NotificationManager.IMPORTANCE_DEFAULT)
        val manager = getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(channel)
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            "START" -> startTimer()
            "STOP" -> stopTimer()
        }
        return START_REDELIVER_INTENT
    }

    private fun startTimer() {
        if (isRunning) return

        isRunning = true
        currentSeconds = 0

        startForeground(SERVICE_ID, createNotification(0))

        timerJob = scope.launch {
            while (isRunning) {
                delay(1000)
                currentSeconds++
                updateNotification(currentSeconds)
            }
        }
    }

    private fun stopTimer() {
        isRunning = false
        timerJob?.cancel()
        timerJob = null

        stopForeground(STOP_FOREGROUND_REMOVE)
        stopSelf()
    }

    private fun updateNotification(seconds: Int) {
        val notificationManager = getSystemService(NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.notify(SERVICE_ID, createNotification(seconds))
    }

    private fun createNotification(seconds: Int): Notification {
        val intent = Intent(this, MainActivity::class.java)
        val pendingIntent = PendingIntent.getActivity(
            this, 0, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("Счетчик времени")
            .setContentText("Прошло $seconds секунд")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentIntent(pendingIntent)
            .setOngoing(true)
            .build()
    }

    override fun onDestroy() {
        super.onDestroy()
        isRunning = false
        timerJob?.cancel()
        scope.cancel()
    }
}