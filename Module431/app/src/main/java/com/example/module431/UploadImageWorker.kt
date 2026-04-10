package com.example.module43

import android.content.Context
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.Data
import androidx.work.WorkerParameters
import kotlinx.coroutines.delay
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.UUID

class UploadImageWorker(context: Context, params: WorkerParameters) :
    CoroutineWorker(context, params) {
    override suspend fun doWork(): Result = withContext(Dispatchers.Default) {
        return@withContext try {
            Log.d("UploadImageWorker", "Начинаем загрузку в облако...")

            val watermarkedPath = inputData.getString("watermarked_image_path") ?: ""

            for (i in 1..10) {
                delay(500)
                setProgress(
                    transferDataObject(
                        step = 3,
                        message = "Шаг 3/3: Загружаем в облако...",
                        imagePath = watermarkedPath,
                        progress = i * 10
                    )
                )
            }

            val cloudUrl = "https://cloud.example.com/images/${UUID.randomUUID()}.jpg"

            val outputData = Data.Builder()
                .putString("cloud_url", cloudUrl)
                .putString("final_image_path", watermarkedPath)
                .build()

            Log.d("UploadImageWorker", "Загрузка завершена: $cloudUrl")
            Result.success(outputData)
        } catch (e: Exception) {
            Log.e("UploadImageWorker", "Ошибка при загрузке: ${e.message}")
            Result.failure()
        }
    }
}