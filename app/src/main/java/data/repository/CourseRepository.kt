
package com.example.academicwrite.data.repository

import com.example.academicwrite.data.local.dao.CourseDao
import com.example.academicwrite.data.local.entity.CourseEntity
import kotlinx.coroutines.flow.Flow

class CourseRepository(
    private val courseDao: CourseDao
) {

    // Get all courses
    fun getAllCourses(): Flow<List<CourseEntity>> {
        return courseDao.getAllCourses()
    }

    // Get a course by ID
    suspend fun getCourseById(courseId: Int): CourseEntity? {
        return courseDao.getCourseById(courseId)
    }

    // Insert a course
    suspend fun insertCourse(course: CourseEntity) {
        courseDao.insertCourse(course)
    }

    // Insert multiple courses
    suspend fun insertCourses(courses: List<CourseEntity>) {
        courseDao.insertCourses(courses)
    }

    // Update a course
    suspend fun updateCourse(course: CourseEntity) {
        courseDao.updateCourse(course)
    }

    // Delete a course
    suspend fun deleteCourse(course: CourseEntity) {
        courseDao.deleteCourse(course)
    }

    // Delete all courses
    suspend fun deleteAllCourses() {
        courseDao.deleteAllCourses()
    }

    // Reset progress of all courses
    suspend fun resetAllCourseProgress() {
        courseDao.resetAllCourseProgress()
    }
}
