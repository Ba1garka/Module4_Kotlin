package com.example.module6_3.presentation.ui.screen.login

import com.example.module6_3.domain.model.UserEntity

sealed interface LoginState {
    data object Idle : LoginState
    data object Loading : LoginState
    data class Success(val user: UserEntity) : LoginState
    data class Error(val message: String) : LoginState
}