package com.example.academicwrite.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.academicwrite.data.local.entity.ActivityEntity
import com.example.academicwrite.data.repository.ActivityRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ActivityViewModel(
    private val repository: ActivityRepository
) : ViewModel() {

    // Observe all practice activities
    val activities: StateFlow<List<ActivityEntity>> =
        repository.getAllActivities().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Observe total activity count
    val activityCount: StateFlow<Int> =
        repository.getActivityCount().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0
        )

    // Observe total score
    val totalScore: StateFlow<Int?> =
        repository.getTotalScore().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0
        )

    // Observe total questions
    val totalQuestions: StateFlow<Int?> =
        repository.getTotalQuestions().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0
        )

    // Insert a practice activity
    fun insertActivity(activity: ActivityEntity) {
        viewModelScope.launch {
            repository.insertActivity(activity)
        }
    }

    // Delete one activity
    fun deleteActivity(activity: ActivityEntity) {
        viewModelScope.launch {
            repository.deleteActivity(activity)
        }
    }

    // Delete all activities
    fun deleteAllActivities() {
        viewModelScope.launch {
            repository.deleteAllActivities()
        }
    }
}