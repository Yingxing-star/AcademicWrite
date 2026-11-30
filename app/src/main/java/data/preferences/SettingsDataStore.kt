
package com.example.academicwrite.data.preferences

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(
    name = "academicwrite_settings"
)

class SettingsDataStore(private val context: Context) {

    companion object {
        val SOUND_ENABLED = booleanPreferencesKey("sound_enabled")
        val DIFFICULTY = stringPreferencesKey("difficulty")
        val LARGE_TEXT = booleanPreferencesKey("large_text")
    }

    val soundEnabled: Flow<Boolean> =
        context.dataStore.data.map { preferences ->
            preferences[SOUND_ENABLED] ?: true
        }

    val difficulty: Flow<String> =
        context.dataStore.data.map { preferences ->
            preferences[DIFFICULTY] ?: "Beginner"
        }

    val largeText: Flow<Boolean> =
        context.dataStore.data.map { preferences ->
            preferences[LARGE_TEXT] ?: false
        }

    suspend fun updateSoundEnabled(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[SOUND_ENABLED] = enabled
        }
    }

    suspend fun updateDifficulty(level: String) {
        context.dataStore.edit { preferences ->
            preferences[DIFFICULTY] = level
        }
    }

    suspend fun updateLargeText(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[LARGE_TEXT] = enabled
        }
    }
}
