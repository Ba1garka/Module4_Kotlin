package com.example.module6_1.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.module6_1.RetrofitClient
import com.example.module6_1.data.repository.PhotoRepositoryImpl
import com.example.module6_1.domain.usecase.GetPhotosUseCase
import com.example.module6_1.presentation.ui.screen.list.PhotoListIntent
import com.example.module6_1.presentation.ui.screen.list.PhotoListState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PhotoListViewModel() : ViewModel() {

    val getPhotosUseCase = GetPhotosUseCase(PhotoRepositoryImpl(RetrofitClient.photoDataSource))
    private val _state = MutableStateFlow<PhotoListState>(PhotoListState.Loading)
    val state: StateFlow<PhotoListState> = _state.asStateFlow()

    init {
        loadPhotos()
    }

    fun onIntent(intent: PhotoListIntent) {
        when (intent) {
            is PhotoListIntent.LoadPhotos -> loadPhotos()
            is PhotoListIntent.Refresh -> refresh()
        }
    }

    private fun loadPhotos() {
        viewModelScope.launch {
            _state.value = PhotoListState.Loading

            getPhotosUseCase(20)
                .onSuccess { photos ->
                    _state.value = PhotoListState.Success(photos)
                }
                .onFailure { error ->
                    _state.value = PhotoListState.Error(error.message ?: "Ошибка загрузки")
                }
        }
    }

    private fun refresh() {
        loadPhotos()
    }
}