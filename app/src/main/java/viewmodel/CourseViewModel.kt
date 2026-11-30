
package com.example.academicwrite.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.academicwrite.data.local.entity.CourseEntity
import com.example.academicwrite.data.repository.CourseRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CourseViewModel(
    private val repository: CourseRepository
) : ViewModel() {

    // Observe all courses from the database
    val courses: StateFlow<List<CourseEntity>> =
        repository.getAllCourses().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Insert default courses if the database is empty
    fun initializeCoursesIfEmpty() {
        viewModelScope.launch {

            val existingCourses = repository.getAllCourses().first()

            if (existingCourses.isEmpty()) {

                val defaultCourses = listOf(

                    CourseEntity(
                        title = "Understanding the Assignment",
                        description = "Understand task requirements, instructions and assessment criteria.",
                        progress = 0
                    ),

                    CourseEntity(
                        title = "Essay Structure",
                        description = "Learn how to organise introductions, body paragraphs and conclusions.",
                        progress = 35
                    ),

                    CourseEntity(
                        title = "Paragraph Development",
                        description = "Develop clear arguments with explanations and supporting evidence.",
                        progress = 0
                    ),

                    CourseEntity(
                        title = "Academic Language",
                        description = "Use formal, precise and objective language in academic writing.",
                        progress = 60
                    ),

                    CourseEntity(
                        title = "Research & Referencing",
                        description = "Find reliable academic sources and practise correct referencing.",
                        progress = 0
                    ),

                    CourseEntity(
                        title = "Editing & Proofreading",
                        description = "Improve clarity, grammar, structure and consistency.",
                        progress = 0
                    )
                )

                repository.insertCourses(defaultCourses)
            }
        }
    }

    // Update a course
    fun updateCourse(course: CourseEntity) {
        viewModelScope.launch {
            repository.updateCourse(course)
        }
    }

    // Delete a course
    fun deleteCourse(course: CourseEntity) {
        viewModelScope.launch {
            repository.deleteCourse(course)
        }
    }

    // Delete all courses
    fun deleteAllCourses() {
        viewModelScope.launch {
            repository.deleteAllCourses()
        }
    }

    // Reset progress of all courses
    fun resetAllCourseProgress() {
        viewModelScope.launch {
            repository.resetAllCourseProgress()
        }
    }
}


