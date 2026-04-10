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

fun transferDataObject(
    step: Int,
    message: String,
    imagePath: String = "",
    progress: Int = 0
): Data {
    return Data.Builder()
        .putInt("step", step)
        .putString("message", message)
        .putString("image_path", imagePath)
        .putInt("progress", progress)
        .build()
}

class CompressImageWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result = withContext(Dispatchers.Default) {
        return@withContext try {
            Log.d("CompressImageWorker", "Начинаем сжатие фото...")

            val inputPath = inputData.getString("image_path") ?: ""

            for (i in 1..10) {
                delay(1000)
                setProgress( //позволяет отправлять промежуточный прогресс выполнения задачи в WorkManager, а тот уже транслирует их всем, кто подписан на этот WorkRequest.
                    transferDataObject(
                        step = 1,
                        message = "Шаг 1/3: Сжимаем фото...",
                        imagePath = inputPath,
                        progress = i * 10
                    )
                )
            }

            val compressedPath = applicationContext.filesDir.path + "/compress_${UUID.randomUUID()}.jpg"

            val outputData = Data.Builder() //  выходные данные для следующего Worker
                .putString("compressed_image_path", compressedPath)
                .putString("original_message", inputData.getString("message") ?: "")
                .build()

            Log.d("CompressImageWorker", "Сжатие завершено: $compressedPath")
            Result.success(outputData)
        } catch (e: Exception) {
            Log.e("CompressImageWorker", "Ошибка при сжатии: ${e.message}")
            Result.failure()
        }
    }

}