package com.example.module51.ui.screen.photo

import android.graphics.Bitmap
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.module51.data.PhotoDataSource
import com.example.module51.data.PhotoRepository
import com.example.module51.domain.photo.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PhotoViewModel : ViewModel() {

    private val getPhotosUseCase = GetPhotosUseCase(
        photoRepository = PhotoRepository(PhotoDataSource())
    )
    private val savePhotoUseCase = SavePhotoUseCase(
        photoRepository = PhotoRepository(PhotoDataSource())
    )
    private val deletePhotoUseCase = DeletePhotoUseCase(
        photoRepository = PhotoRepository(PhotoDataSource())
    )
    private val exportPhotoUseCase = ExportPhotoUseCase(
        photoRepository = PhotoRepository(PhotoDataSource())
    )

    private val _uiState: MutableStateFlow<PhotoState> = MutableStateFlow(PhotoState.Loading)
    val uiState: StateFlow<PhotoState> = _uiState.asStateFlow()

    private val _exportResult = MutableStateFlow<Boolean?>(null)
    val exportResult: StateFlow<Boolean?> = _exportResult.asStateFlow()

    init {
        loadAllPhotos()
    }

    fun loadAllPhotos() {
        viewModelScope.launch {
            _uiState.emit(PhotoState.Loading)
            getPhotosUseCase.invoke().fold(
                onSuccess = { photos ->
                    _uiState.emit(PhotoState.Content(photos))
                },
                onFailure = { error ->
                    _uiState.emit(PhotoState.Error(error.message.orEmpty()))
                }
            )
        }
    }

    fun onIntent(intent: PhotoIntent) {
        when (intent) {
            is PhotoIntent.Load -> {
                loadAllPhotos()
            }
            is PhotoIntent.TakePhoto -> {
                viewModelScope.launch {
                    savePhotoUseCase.invoke(intent.bitmap).fold(
                        onSuccess = { newPhoto ->
                            val currentState = _uiState.value
                            if (currentState is PhotoState.Content) {
                                _uiState.emit(PhotoState.Content(listOf(newPhoto) + currentState.photos))
                            } else {
                                loadAllPhotos()
                            }
                        },
                        onFailure = { error ->
                            _uiState.emit(PhotoState.Error(error.message.orEmpty()))
                        }
                    )
                }
            }
            is PhotoIntent.DeletePhoto -> {
                viewModelScope.launch {
                    deletePhotoUseCase.invoke(intent.photo).fold(
                        onSuccess = {
                            val currentState = _uiState.value
                            if (currentState is PhotoState.Content) {
                                val updatedPhotos = currentState.photos.filter {
                                    it.path != intent.photo.path
                                }
                                _uiState.emit(PhotoState.Content(updatedPhotos))
                            }
                        },
                        onFailure = { error ->
                            _uiState.emit(PhotoState.Error(error.message.orEmpty()))
                        }
                    )
                }
            }
            is PhotoIntent.ExportPhoto -> {
                viewModelScope.launch {
                    exportPhotoUseCase.invoke(intent.photo).fold(
                        onSuccess = { success ->
                            _exportResult.emit(success)
                        },
                        onFailure = {
                            _exportResult.emit(false)
                        }
                    )
                }
            }
        }
    }

    fun clearExportResult() {
        _exportResult.value = null
    }
}