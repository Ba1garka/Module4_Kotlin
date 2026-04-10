package com.example.module33.domain.usecase


import com.example.module33.data.local.PreferencesDataStore
import javax.inject.Inject

class SetColorEnabledUseCase @Inject constructor(
    private val preferencesDataStore: PreferencesDataStore
) {
    suspend operator fun invoke(enabled: Boolean) {
        preferencesDataStore.setColorEnabled(enabled)
    }
}