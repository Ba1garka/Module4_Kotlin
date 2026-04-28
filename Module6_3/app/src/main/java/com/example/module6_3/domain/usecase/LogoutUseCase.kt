package com.example.module6_3.domain.usecase

import com.example.module6_3.data.source.TokenDataStore

class LogoutUseCase(
    private val tokenDataStore: TokenDataStore
) {
    suspend operator fun invoke() {
        tokenDataStore.clearToken()
    }
}