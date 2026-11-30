package com.example.academicwrite.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "activities")
data class ActivityEntity(

    @PrimaryKey(autoGenerate = true)
    val activityId: Int = 0,

    val activityName: String,

    val score: Int,

    val totalQuestions: Int,

    val completedAt: Long = System.currentTimeMillis()
)
