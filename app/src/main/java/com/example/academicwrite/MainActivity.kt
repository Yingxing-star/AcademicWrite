
package com.example.academicwrite

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import com.example.academicwrite.data.local.DatabaseProvider
import com.example.academicwrite.data.preferences.SettingsDataStore
import com.example.academicwrite.data.repository.ActivityRepository
import com.example.academicwrite.data.repository.CourseRepository
import com.example.academicwrite.data.repository.SettingsRepository
import com.example.academicwrite.navigation.AcademicWriteNavigation
import com.example.academicwrite.viewmodel.ViewModelFactory

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize Room Database
        val database = DatabaseProvider.getDatabase(applicationContext)

        // Initialize Repositories
        val courseRepository = CourseRepository(database.courseDao())
        val activityRepository = ActivityRepository(database.activityDao())

        // Initialize DataStore
        val settingsDataStore = SettingsDataStore(applicationContext)
        val settingsRepository = SettingsRepository(settingsDataStore)

        // Create ViewModel Factory
        val viewModelFactory = ViewModelFactory(
            courseRepository,
            activityRepository,
            settingsRepository
        )

        // Set up application UI
        setContent {
            MaterialTheme {
                AcademicWriteNavigation(
                    viewModelFactory = viewModelFactory
                )
            }
        }
    }
}



