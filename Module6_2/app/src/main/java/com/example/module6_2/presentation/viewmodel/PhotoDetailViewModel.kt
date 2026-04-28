package com.example.module6_2.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.module6_2.data.repository.FavoriteRepositoryImpl
import com.example.module6_2.data.repository.PrizeRepositoryImpl
import com.example.module6_2.data.source.PrizeDataSource
import com.example.module6_2.data.source.UserDataSource
import com.example.module6_2.domain.model.PrizeEntity
import com.example.module6_2.domain.usecase.AddFavoriteUseCase
import com.example.module6_2.domain.usecase.GetFavoritesUseCase
import com.example.module6_2.domain.usecase.GetPrizeDetailUseCase
import com.example.module6_2.domain.usecase.RemoveFavoriteUseCase
import com.example.module6_2.presentation.ui.screen.detail.PhotoDetailState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PhotoDetailViewModel : ViewModel() {

    private val getPrizeDetailUseCase = GetPrizeDetailUseCase(
        PrizeRepositoryImpl(PrizeDataSource())
    )
    private val addFavoriteUseCase = AddFavoriteUseCase(
        FavoriteRepositoryImpl(UserDataSource())
    )
    private val removeFavoriteUseCase = RemoveFavoriteUseCase(
        FavoriteRepositoryImpl(UserDataSource())
    )

    private val _state = MutableStateFlow<PhotoDetailState>(PhotoDetailState.Loading)
    val state: StateFlow<PhotoDetailState> = _state.asStateFlow()

    private var currentPhoto: PrizeEntity? = null
    private var currentIsFavorite: Boolean = false

    fun loadPhoto(photoId: String) {
        viewModelScope.launch {
            _state.value = PhotoDetailState.Loading

            val result = getPrizeDetailUseCase(photoId)

            result.onSuccess { photo ->
                currentPhoto = photo
                checkIsFavorite(photoId)
            }.onFailure { error ->
                _state.value = PhotoDetailState.Error(error.message ?: "Ошибка загрузки")
            }
        }
    }

    private fun checkIsFavorite(photoId: String) {
        viewModelScope.launch {
            val favoritesResult = GetFavoritesUseCase(
                FavoriteRepositoryImpl(UserDataSource())
            )()

            favoritesResult.onSuccess { favorites ->
                currentIsFavorite = favorites.any { it.id == photoId }
                currentPhoto?.let { photo ->
                    _state.value = PhotoDetailState.Success(photo, currentIsFavorite)
                }
            }.onFailure {
                currentPhoto?.let { photo ->
                    _state.value = PhotoDetailState.Success(photo, false)
                }
            }
        }
    }

    fun toggleFavorite(photoId: String, isCurrentlyFavorite: Boolean) {
        viewModelScope.launch {
            _state.value = PhotoDetailState.FavoriteLoading

            val result = if (isCurrentlyFavorite) {
                removeFavoriteUseCase(photoId)
            } else {
                addFavoriteUseCase(photoId)
            }

            result.onSuccess {
                currentIsFavorite = !isCurrentlyFavorite
                currentPhoto?.let { photo ->
                    _state.value = PhotoDetailState.Success(photo, currentIsFavorite)
                }
            }.onFailure { error ->
                currentPhoto?.let { photo ->
                    _state.value = PhotoDetailState.Error(error.message ?: "Ошибка при добавлении в избранное")
                }
            }
        }
    }
}