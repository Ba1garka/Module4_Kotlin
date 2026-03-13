package com.example.module43

import android.content.Context
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.Data
import androidx.work.WorkerParameters
import kotlinx.coroutines.delay
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.util.UUID


class WatermarkWorker(context: Context, params: WorkerParameters) :
    CoroutineWorker(context, params) {
    override suspend fun doWork(): Result = withContext(Dispatchers.Default) {
        return@withContext try {
            Log.d("AddWatermarkWorker", "Начинаем добавление водяного знака...")

            val compressedPath = inputData.getString("compressed_image_path") ?: ""

            for (i in 1..10) {
                delay(800)
                setProgressAsync(
                    transferDataObject(
                        step = 2,
                        message = "Шаг 2/3: Добавляем водяной знак...",
                        imagePath = compressedPath,
                        progress = i * 10
                    )
                )
            }

            val watermarkedPath = applicationContext.filesDir.path + "/watermarked_${UUID.randomUUID()}.jpg"

            val outputData = Data.Builder()
                .putString("watermarked_image_path", watermarkedPath)
                .build()

            Log.d("AddWatermarkWorker", "Водяной знак добавлен: $watermarkedPath")
            Result.success(outputData)
        } catch (e: Exception) {
            Log.e("AddWatermarkWorker", "Ошибка при добавлении водяного знака: ${e.message}")
            Result.failure()
        }
    }

}
