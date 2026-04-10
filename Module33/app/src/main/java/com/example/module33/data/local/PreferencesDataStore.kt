package com.example.module33.data.local


import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(
    name = "app_preferences"
)

class PreferencesDataStore(private val context: Context) {

    companion object {
        val COLOR_ENABLED = booleanPreferencesKey("color_enabled")
    }

    val isCompletedTaskColorEnabled: Flow<Boolean> = context.dataStore.data
        .map { preferences ->
            preferences[COLOR_ENABLED] ?: true
        }

    suspend fun setColorEnabled(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[COLOR_ENABLED] = enabled
        }
    }
}