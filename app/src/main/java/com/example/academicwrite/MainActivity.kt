package com.example.academicwrite

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import com.example.academicwrite.data.local.DatabaseProvider
import com.example.academicwrite.data.repository.ActivityRepository
import com.example.academicwrite.data.repository.CourseRepository
import com.example.academicwrite.navigation.AcademicWriteNavigation
import com.example.academicwrite.viewmodel.ViewModelFactory

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Create Room database
        val database = DatabaseProvider.getDatabase(
            applicationContext
        )

        // Create repositories
        val courseRepository = CourseRepository(
            database.courseDao()
        )

        val activityRepository = ActivityRepository(
            database.activityDao()
        )

        // Create ViewModel Factory
        val viewModelFactory = ViewModelFactory(
            courseRepository,
            activityRepository
        )

        // Display the application
        setContent {
            MaterialTheme {
                AcademicWriteNavigation(
                    viewModelFactory = viewModelFactory
                )
            }
        }
    }
}


