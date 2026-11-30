
package com.example.academicwrite.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.academicwrite.data.repository.ActivityRepository
import com.example.academicwrite.data.repository.CourseRepository
import com.example.academicwrite.data.repository.DictionaryRepository
import com.example.academicwrite.data.repository.SettingsRepository

class ViewModelFactory(
    private val courseRepository: CourseRepository,
    private val activityRepository: ActivityRepository,
    private val settingsRepository: SettingsRepository,
    private val dictionaryRepository: DictionaryRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {
        return when {

            modelClass.isAssignableFrom(CourseViewModel::class.java) -> {
                CourseViewModel(courseRepository) as T
            }

            modelClass.isAssignableFrom(ActivityViewModel::class.java) -> {
                ActivityViewModel(activityRepository) as T
            }

            modelClass.isAssignableFrom(SettingsViewModel::class.java) -> {
                SettingsViewModel(
                    settingsRepository,
                    activityRepository,
                    courseRepository
                ) as T
            }

            modelClass.isAssignableFrom(DictionaryViewModel::class.java) -> {
                DictionaryViewModel(dictionaryRepository) as T
            }

            else -> {
                throw IllegalArgumentException(
                    "Unknown ViewModel class: ${modelClass.name}"
                )
            }
        }
    }
}

