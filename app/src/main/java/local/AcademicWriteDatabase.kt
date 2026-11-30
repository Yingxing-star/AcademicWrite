package com.example.academicwrite.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.academicwrite.data.local.dao.ActivityDao
import com.example.academicwrite.data.local.dao.CourseDao
import com.example.academicwrite.data.local.entity.ActivityEntity
import com.example.academicwrite.data.local.entity.CourseEntity

@Database(
    entities = [
        CourseEntity::class,
        ActivityEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AcademicWriteDatabase : RoomDatabase() {

    abstract fun courseDao(): CourseDao

    abstract fun activityDao(): ActivityDao
}
