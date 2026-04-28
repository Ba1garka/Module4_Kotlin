package com.example.module6_1.presentation.viewmodel

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.module6_1.RetrofitClient
import com.example.module6_1.data.repository.PhotoRepositoryImpl
import com.example.module6_1.data.source.PhotoDownloadDataSource
import com.example.module6_1.domain.model.PhotoEntity
import com.example.module6_1.domain.usecase.GetPhotosUseCase
import com.example.module6_1.presentation.ui.screen.detail.PhotoDetailIntent
import com.example.module6_1.presentation.ui.screen.detail.PhotoDetailState
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.File

class PhotoDetailViewModel() : ViewModel() {
    val getPhotosUseCase = GetPhotosUseCase(PhotoRepositoryImpl(RetrofitClient.photoDataSource))
    private val downloadDataSource = PhotoDownloadDataSource()

    private val _state = MutableStateFlow<PhotoDetailState>(PhotoDetailState.Loading)
    val state: StateFlow<PhotoDetailState> = _state.asStateFlow()

    private val _tempFileReady = MutableSharedFlow<File>()
    val tempFileReady = _tempFileReady

    private var tempFile: File? = null
    private var currentPhoto: PhotoEntity? = null

    fun onIntent(intent: PhotoDetailIntent) {
        when (intent) {
            is PhotoDetailIntent.LoadPhoto -> loadPhoto(intent.photoId)
            is PhotoDetailIntent.DownloadPhoto -> downloadPhoto(intent.imageUrl, intent.photoId)
            is PhotoDetailIntent.ResetDownloadState -> resetState()
        }
    }

    private fun loadPhoto(photoId: String) {
        viewModelScope.launch {
            _state.value = PhotoDetailState.Loading

            val result = getPhotosUseCase()
            result.onSuccess { photos ->
                val photo = photos.find { it.id == photoId }
                if (photo != null) {
                    currentPhoto = photo
                    _state.value = PhotoDetailState.Success(photo)
                } else {
                    _state.value = PhotoDetailState.Error("Фото не найдено")
                }
            }.onFailure { error ->
                _state.value = PhotoDetailState.Error(error.message ?: "Ошибка загрузки")
            }
        }
    }

    fun saveToUri(targetUri: Uri) {
        viewModelScope.launch {
            tempFile?.let { file ->
                downloadDataSource.saveToSelectedUri(file, targetUri)
                    .onSuccess {
                        _state.value = PhotoDetailState.DownloadSuccess
                        tempFile = null
                    }
                    .onFailure { error ->
                        _state.value = PhotoDetailState.DownloadError(error.message ?: "Ошибка сохранения")
                    }
            }
        }
    }

    fun clearTempFile() {
        tempFile?.delete()
        tempFile = null
    }

    private fun downloadPhoto(imageUrl: String, photoId: String) {
        viewModelScope.launch {
            _state.value = PhotoDetailState.Downloading

            val fileName = "Photo_${photoId}_${System.currentTimeMillis()}.jpg"

            downloadDataSource.downloadToTempFile(imageUrl, fileName)
                .onSuccess { file ->
                    tempFile = file
                    _tempFileReady.emit(file)
                }
                .onFailure { error ->
                    _state.value = PhotoDetailState.DownloadError(error.message ?: "Ошибка скачивания")
                }
        }
    }

    private fun resetState() {
        val current = currentPhoto
        if (current != null) {
            _state.value = PhotoDetailState.Success(current)
        } else {
            _state.value = PhotoDetailState.Loading
        }
    }
}