package com.example.module42

import android.app.Service
import android.content.Intent
import android.os.Binder
import android.os.IBinder
import android.util.Log
import kotlinx.coroutines.*

class RandomService : Service() {
    private val TAG = "Random"

    inner class RandomBinder : Binder() {
        val getService: RandomService = this@RandomService
    }

    private val binder = RandomBinder()
    private val scope = CoroutineScope(Dispatchers.Main)
    private var currentNumber = 0
    private var isGenerating = false

    override fun onCreate() {
        super.onCreate()
        Log.d(TAG, "Сервис создан")
        startNumberGeneration()
    }

    private fun startNumberGeneration() {
        if (isGenerating) return

        isGenerating = true
        scope.launch {
            while (isGenerating) {
                currentNumber = (0..100).random()
                Log.d(TAG, "Сгенерированное число: $currentNumber")
                delay(1000)
            }
        }
    }

    fun getCurrentNumber(): Int = currentNumber

    override fun onBind(intent: Intent?): IBinder {
        Log.d(TAG, "Сервис привязан")
        return binder
    }

    override fun onUnbind(intent: Intent?): Boolean {
        Log.d(TAG, "Сервис отвязан")
        return super.onUnbind(intent)
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "Сервис уничтожен")
        isGenerating = false
        scope.cancel()
    }
}