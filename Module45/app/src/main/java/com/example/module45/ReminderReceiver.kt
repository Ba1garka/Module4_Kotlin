package com.example.module45

import android.R
import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import androidx.core.app.NotificationCompat

class ReminderReceiver : BroadcastReceiver() {
    private val TAG = "ReminderReceiver"
    // onReceive вызывается когда приходит системное событие, на которое мы подписались
    override fun onReceive(context: Context, intent: Intent) {
        when (intent.action) {
            "REMINDER_ACTION" -> {
                showNotification(context)
                if (ReminderService.isEnabled(context)) {
                    ReminderService.start(context)
                }
            }
            Intent.ACTION_BOOT_COMPLETED -> {
                if (ReminderService.isEnabled(context)) {
                    ReminderService.start(context)
                }
            }
            else -> {
                Log.d(TAG, "Неизвестный action: ${intent.action}")
            }
        }
    }

    private fun showNotification(context: Context) {
        val notification = NotificationCompat.Builder(context, "channel")
            .setContentTitle("Напоминание")
            .setContentText("Время принять таблетку!")
            .setSmallIcon(R.drawable.ic_dialog_info)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()

        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.notify(1, notification)
    }
}