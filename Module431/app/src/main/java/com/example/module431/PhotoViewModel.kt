package com.example.module43


import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.work.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID



class PhotoViewModel : ViewModel() {

    private val workManager = WorkManager.getInstance(Application())

    private val _state = MutableStateFlow(PhotoState())
    val state: StateFlow<PhotoState> = _state.asStateFlow()

    private var currentWorkId: UUID? = null

    fun startProcessing() {
        _state.value = PhotoState(isProcessing = true, statusMessage = "Начинаем обработку...", progress = 0)

        val compressWorker = OneTimeWorkRequestBuilder<CompressImageWorker>()
            .setInputData(
                transferDataObject(step = 1, message = "Подготовка к сжатию", imagePath = "sample_image_path")
            )
            .addTag("photo_processing_chain")
            .build()

        val watermarkWorker = OneTimeWorkRequestBuilder<WatermarkWorker>()
            .addTag("photo_processing_chain")
            .build()

        val uploadWorker = OneTimeWorkRequestBuilder<UploadImageWorker>()
            .addTag("photo_processing_chain")
            .build()

        currentWorkId = compressWorker.id

        workManager.beginUniqueWork(
            "photo_processing_chain",
            ExistingWorkPolicy.REPLACE,
            compressWorker
        )
            .then(watermarkWorker)
            .then(uploadWorker)
            .enqueue()

        observeWorkProgress()
    }

    private fun observeWorkProgress() {
        viewModelScope.launch {
            // отслеживаем Worker'ы по тегу
            workManager.getWorkInfosByTagLiveData("photo_processing_chain")
                .observeForever { workInfos ->
                    processWorkInfos(workInfos)
                }
        }
    }

    private fun processWorkInfos(workInfos: List<WorkInfo>) {
        if (workInfos.isEmpty()) return

        // находим  Worker который сейчас выполняется
        val activeWorkInfo = workInfos.find { it.state == WorkInfo.State.RUNNING }
        val anyFailed = workInfos.any { it.state == WorkInfo.State.FAILED }
        val allFinished = workInfos.all {
            it.state == WorkInfo.State.SUCCEEDED || it.state == WorkInfo.State.FAILED ||
                    it.state == WorkInfo.State.CANCELLED
        }

        when {
            anyFailed -> {
                val errorMessage = workInfos
                    .find { it.state == WorkInfo.State.FAILED }?.outputData?.getString("error") ?: "Произошла ошибка при обработке"

                _state.value = _state.value.copy(
                    isProcessing = false,
                    statusMessage = "Ошибка!",
                    errorMessage = errorMessage,
                    isCompleted = false
                )
            }

            allFinished && workInfos.all { it.state == WorkInfo.State.SUCCEEDED } -> {
                val uploadWorkerInfo = workInfos.find { workInfo ->
                    workInfo.tags.contains("photo_processing_chain") &&
                            workInfo.state == WorkInfo.State.SUCCEEDED &&
                            workInfo.outputData.keyValueMap.containsKey("cloud_url")
                }

                val cloudUrl = uploadWorkerInfo?.outputData?.getString("cloud_url") ?: "неизвестно"

                _state.value = _state.value.copy(
                    isProcessing = false,
                    statusMessage = "Готово!",
                    resultMessage = "Фото загружено!${cloudUrl}",
                    progress = 100,
                    isCompleted = true
                )
            }

            activeWorkInfo != null -> {
                // обновляем прогресс на основе данных от активного Worker
                val progress = activeWorkInfo.progress
                val message = progress.getString("message") ?: "Обработка..."
                val progressValue = progress.getInt("progress", 0)

                _state.value = _state.value.copy(
                    isProcessing = true,
                    statusMessage = message,
                    progress = progressValue
                )
            }
        }
    }

    fun cancelProcessing() {
        workManager.cancelUniqueWork("photo_processing_chain")
        _state.value = PhotoState(
            statusMessage = "Обработка отменена",
            errorMessage = "Операция была отменена пользователем"
        )
    }

    fun resetState() {
        _state.value = PhotoState(
            statusMessage = "Нажмите кнопку для начала обработки"
        )
    }
}