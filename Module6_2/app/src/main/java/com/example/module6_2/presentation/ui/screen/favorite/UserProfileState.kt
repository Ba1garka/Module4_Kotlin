package com.example.module6_2.presentation.ui.screen.favorite


import com.example.module6_2.domain.model.User

sealed interface UserProfileState {
    data object Loading : UserProfileState
    data class Success(val user: User) : UserProfileState
    data class Error(val message: String) : UserProfileState
}