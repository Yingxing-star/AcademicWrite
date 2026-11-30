package com.example.academicwrite.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "courses")
data class CourseEntity(

    @PrimaryKey(autoGenerate = true)
    val courseId: Int = 0,

    val title: String,

    val description: String,

    val progress: Int = 0,

    val isCompleted: Boolean = false
)
