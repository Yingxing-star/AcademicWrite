
package com.example.academicwrite.data.repository

import com.example.academicwrite.data.preferences.SettingsDataStore
import kotlinx.coroutines.flow.Flow

class SettingsRepository(
    private val settingsDataStore: SettingsDataStore
) {

    // Read sound setting
    val soundEnabled: Flow<Boolean> =
        settingsDataStore.soundEnabled

    // Read difficulty setting
    val difficulty: Flow<String> =
        settingsDataStore.difficulty

    // Read large text setting
    val largeText: Flow<Boolean> =
        settingsDataStore.largeText

    // Update sound setting
    suspend fun updateSoundEnabled(enabled: Boolean) {
        settingsDataStore.updateSoundEnabled(enabled)
    }

    // Update difficulty setting
    suspend fun updateDifficulty(level: String) {
        settingsDataStore.updateDifficulty(level)
    }

    // Update large text setting
    suspend fun updateLargeText(enabled: Boolean) {
        settingsDataStore.updateLargeText(enabled)
    }
}
