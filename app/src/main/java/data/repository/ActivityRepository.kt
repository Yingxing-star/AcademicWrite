package com.example.academicwrite.data.repository

import com.example.academicwrite.data.local.dao.ActivityDao
import com.example.academicwrite.data.local.entity.ActivityEntity
import kotlinx.coroutines.flow.Flow

class ActivityRepository(
    private val activityDao: ActivityDao
) {

    // Get all activities
    fun getAllActivities(): Flow<List<ActivityEntity>> {
        return activityDao.getAllActivities()
    }

    // Get an activity by ID
    suspend fun getActivityById(activityId: Int): ActivityEntity? {
        return activityDao.getActivityById(activityId)
    }

    // Insert one activity
    suspend fun insertActivity(activity: ActivityEntity) {
        activityDao.insertActivity(activity)
    }

    // Insert multiple activities
    suspend fun insertActivities(activities: List<ActivityEntity>) {
        activityDao.insertActivities(activities)
    }

    // Get total activity count
    fun getActivityCount(): Flow<Int> {
        return activityDao.getActivityCount()
    }

    // Get total score
    fun getTotalScore(): Flow<Int?> {
        return activityDao.getTotalScore()
    }

    // Get total questions
    fun getTotalQuestions(): Flow<Int?> {
        return activityDao.getTotalQuestions()
    }

    // Delete one activity
    suspend fun deleteActivity(activity: ActivityEntity) {
        activityDao.deleteActivity(activity)
    }

    // Delete all activities
    suspend fun deleteAllActivities() {
        activityDao.deleteAllActivities()
    }
}
