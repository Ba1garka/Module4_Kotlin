package com.example.module33.domain.usecase

import com.example.module33.data.local.PreferencesDataStore
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetColorEnabledUseCase @Inject constructor(
    private val preferencesDataStore: PreferencesDataStore
) {
    operator fun invoke(): Flow<Boolean> {
        return preferencesDataStore.isCompletedTaskColorEnabled
    }
}