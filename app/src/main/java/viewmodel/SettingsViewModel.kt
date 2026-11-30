package com.example.academicwrite.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.academicwrite.data.repository.SettingsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val repository: SettingsRepository
) : ViewModel() {

    // Observe sound setting
    val soundEnabled: StateFlow<Boolean> =
        repository.soundEnabled.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = true
        )

    // Observe difficulty setting
    val difficulty: StateFlow<String> =
        repository.difficulty.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = "Beginner"
        )

    // Observe large text setting
    val largeText: StateFlow<Boolean> =
        repository.largeText.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = false
        )

    // Update sound setting
    fun updateSoundEnabled(enabled: Boolean) {
        viewModelScope.launch {
            repository.updateSoundEnabled(enabled)
        }
    }

    // Update difficulty setting
    fun updateDifficulty(level: String) {
        viewModelScope.launch {
            repository.updateDifficulty(level)
        }
    }

    // Update large text setting
    fun updateLargeText(enabled: Boolean) {
        viewModelScope.launch {
            repository.updateLargeText(enabled)
        }
    }
}
