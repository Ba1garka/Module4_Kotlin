package com.example.module45

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.util.Log
import java.util.Calendar

object ReminderService {
    private const val REQUEST_CODE = 100
    private const val TAG = "ReminderService"

    fun start(context: Context) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent("REMINDER_ACTION").setPackage(context.packageName)
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            REQUEST_CODE,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val time = Calendar.getInstance().apply { // время эмулятора + 10 секунд для тестов
            add(Calendar.SECOND, 10)
        }

//        val time = Calendar.getInstance().apply {
//            set(Calendar.HOUR_OF_DAY, 20)
//            set(Calendar.MINUTE, 0)
//            set(Calendar.SECOND, 0)
//            if (timeInMillis <= System.currentTimeMillis()) {
//                add(Calendar.DAY_OF_YEAR, 1)
//            }
//        }

        Log.d(TAG, "Текущее время: ${System.currentTimeMillis()}")
        Log.d(TAG, "Время будильника: ${time.timeInMillis}")

        alarmManager.setExactAndAllowWhileIdle( //для работы в режиме энергосбережения
            AlarmManager.RTC_WAKEUP, // разбудить устройство если спит
            time.timeInMillis, // время срабатывания
            pendingIntent
        )

        setEnabled(context, true)

    }

    fun cancel(context: Context) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent("REMINDER_ACTION").setPackage(context.packageName)
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            REQUEST_CODE,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        alarmManager.cancel(pendingIntent)
        setEnabled(context, false)
    }

    fun isEnabled(context: Context): Boolean {
        val prefs = context.getSharedPreferences("reminder_prefs", Context.MODE_PRIVATE)
        return prefs.getBoolean("enabled", false)
    }

    private fun setEnabled(context: Context, enabled: Boolean) {
        val prefs = context.getSharedPreferences("reminder_prefs", Context.MODE_PRIVATE)
        prefs.edit().putBoolean("enabled", enabled).apply()
    }

    fun getNextText(): String {
        return "через 10 секунд"
    }

//    fun getNextText(): String {
//        val time = Calendar.getInstance()
//        return if (time.get(Calendar.HOUR_OF_DAY) < 20) {
//            "сегодня в 20:00"
//        } else {
//            "завтра в 20:00"
//        }
//    }
}