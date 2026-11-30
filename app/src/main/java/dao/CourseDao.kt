package com.example.academicwrite.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.academicwrite.data.local.entity.CourseEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CourseDao {

    // Get all courses
    @Query("SELECT * FROM courses ORDER BY courseId ASC")
    fun getAllCourses(): Flow<List<CourseEntity>>

    // Get one course by ID
    @Query("SELECT * FROM courses WHERE courseId = :courseId")
    suspend fun getCourseById(courseId: Int): CourseEntity?

    // Insert a course
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCourse(course: CourseEntity)

    // Insert multiple courses
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCourses(courses: List<CourseEntity>)

    // Update a course
    @Update
    suspend fun updateCourse(course: CourseEntity)

    // Delete a course
    @Delete
    suspend fun deleteCourse(course: CourseEntity)

    // Delete all courses
    @Query("DELETE FROM courses")
    suspend fun deleteAllCourses()

    // Reset progress of all courses
    @Query("UPDATE courses SET progress = 0, isCompleted = 0")
    suspend fun resetAllCourseProgress()
}
