package com.example.module6_2.presentation.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.module6_2.TokenManager
import com.example.module6_2.data.repository.AuthRepositoryImpl
import com.example.module6_2.data.source.AuthDataSource
import com.example.module6_2.domain.usecase.LoginUseCase
import com.example.module6_2.presentation.ui.screen.login.LoginState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {

    private val loginUseCase = LoginUseCase(
        AuthRepositoryImpl(AuthDataSource())
    )

    private val _state = MutableStateFlow<LoginState>(LoginState.Idle)
    val state: StateFlow<LoginState> = _state.asStateFlow()

    fun login(username: String, password: String) {
        viewModelScope.launch {
            _state.value = LoginState.Loading

            val result = loginUseCase(username, password)

            result.onSuccess { token ->
                TokenManager.saveToken(token)
                _state.value = LoginState.Success
            }.onFailure { error ->
                _state.value = LoginState.Error(error.message ?: "Ошибка авторизации")
            }
        }
    }
}