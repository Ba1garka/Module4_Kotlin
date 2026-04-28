package com.example.presentation.controller

import com.example.domain.usecase.LoginUseCase
import com.example.presentation.dto.LoginRequest
import com.example.presentation.dto.LoginResponse

class AuthController(
    private val loginUseCase: LoginUseCase
) {
    suspend fun login(request: LoginRequest): LoginResponse? {
        val token = loginUseCase(request.username, request.password)
        return token?.let { LoginResponse(token, request.username) }
    }
}