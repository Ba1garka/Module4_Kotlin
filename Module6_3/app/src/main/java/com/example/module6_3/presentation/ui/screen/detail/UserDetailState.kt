package com.example.module6_3.presentation.ui.screen.detail

import com.example.module6_3.domain.model.UserEntity

sealed interface UserDetailState {
    data object Loading : UserDetailState
    data class Success(val user: UserEntity) : UserDetailState
    data class Error(val message: String) : UserDetailState
}