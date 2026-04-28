package com.example.module6_3.presentation.viewmodel

import com.example.module6_3.domain.usecase.LoginUseCase
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.module6_3.data.repository.AuthRepositoryImpl
import com.example.module6_3.data.source.AuthDataSource
import com.example.module6_3.data.source.TokenDataStore
import com.example.module6_3.presentation.ui.screen.login.LoginState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LoginViewModel() : ViewModel() {

    private val loginUseCase = LoginUseCase(
        AuthRepositoryImpl(AuthDataSource()),
        TokenDataStore()
    )

    private val _state = MutableStateFlow<LoginState>(LoginState.Idle)
    val state: StateFlow<LoginState> = _state.asStateFlow()

    fun login(username: String, password: String) {
        viewModelScope.launch {
            _state.value = LoginState.Loading

            val result = loginUseCase(username, password)

            result.onSuccess { user ->
                _state.value = LoginState.Success(user)
            }.onFailure { error ->
                val message = when {
                    error.message?.contains("401") == true -> "Неверные учётные данные"
                    error.message?.contains("UnknownHost") == true -> "Нет соединения с интернетом"
                    else -> error.message ?: "Ошибка авторизации"
                }
                _state.value = LoginState.Error(message)
            }
        }
    }

    fun resetError() {
        if (_state.value is LoginState.Error) {
            _state.value = LoginState.Idle
        }
    }
}