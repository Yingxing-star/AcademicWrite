package com.example.academicwrite.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.academicwrite.data.repository.ActivityRepository
import com.example.academicwrite.data.repository.CourseRepository
import com.example.academicwrite.data.repository.SettingsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val settingsRepository: SettingsRepository,
    private val activityRepository: ActivityRepository,
    private val courseRepository: CourseRepository
) : ViewModel() {

    // Observe sound setting
    val soundEnabled: StateFlow<Boolean> =
        settingsRepository.soundEnabled.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = true
        )

    // Observe difficulty setting
    val difficulty: StateFlow<String> =
        settingsRepository.difficulty.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = "Beginner"
        )

    // Observe large text setting
    val largeText: StateFlow<Boolean> =
        settingsRepository.largeText.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = false
        )

    // Update sound setting
    fun updateSoundEnabled(enabled: Boolean) {
        viewModelScope.launch {
            settingsRepository.updateSoundEnabled(enabled)
        }
    }

    // Update difficulty setting
    fun updateDifficulty(level: String) {
        viewModelScope.launch {
            settingsRepository.updateDifficulty(level)
        }
    }

    // Update large text setting
    fun updateLargeText(enabled: Boolean) {
        viewModelScope.launch {
            settingsRepository.updateLargeText(enabled)
        }
    }

    // Clear all learning records
    fun clearLearningRecords(
        onComplete: () -> Unit = {}
    ) {
        viewModelScope.launch {
            activityRepository.deleteAllActivities()
            courseRepository.resetAllCourseProgress()

            onComplete()
        }
    }
}
