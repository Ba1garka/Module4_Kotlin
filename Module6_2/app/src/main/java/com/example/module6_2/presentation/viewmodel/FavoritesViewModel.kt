package com.example.module6_2.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.module6_2.data.repository.FavoriteRepositoryImpl
import com.example.module6_2.data.source.UserDataSource
import com.example.module6_2.domain.usecase.GetFavoritesUseCase
import com.example.module6_2.domain.usecase.GetUserProfileUseCase
import com.example.module6_2.presentation.ui.screen.favorite.FavoritesState
import com.example.module6_2.presentation.ui.screen.favorite.UserProfileState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class FavoritesViewModel : ViewModel() {

    private val getUserProfileUseCase = GetUserProfileUseCase(
        FavoriteRepositoryImpl(UserDataSource())
    )

    private val getFavoritesUseCase = GetFavoritesUseCase(
        FavoriteRepositoryImpl(UserDataSource())
    )

    private val _userState = MutableStateFlow<UserProfileState>(UserProfileState.Loading)
    val userState: StateFlow<UserProfileState> = _userState.asStateFlow()

    private val _favoritesState = MutableStateFlow<FavoritesState>(FavoritesState.Loading)
    val favoritesState: StateFlow<FavoritesState> = _favoritesState.asStateFlow()

    fun loadUserProfile() {
        viewModelScope.launch {
            _userState.value = UserProfileState.Loading

            val result = getUserProfileUseCase()

            result.onSuccess { user ->
                _userState.value = UserProfileState.Success(user)
            }.onFailure { error ->
                _userState.value = UserProfileState.Error(error.message ?: "Ошибка загрузки профиля")
            }
        }
    }

    fun loadFavorites() {
        viewModelScope.launch {
            _favoritesState.value = FavoritesState.Loading

            val result = getFavoritesUseCase()

            result.onSuccess { favorites ->
                _favoritesState.value = FavoritesState.Success(favorites)
            }.onFailure { error ->
                _favoritesState.value = FavoritesState.Error(error.message ?: "Ошибка загрузки избранного")
            }
        }
    }

    fun refresh() {
        loadUserProfile()
        loadFavorites()
    }
}