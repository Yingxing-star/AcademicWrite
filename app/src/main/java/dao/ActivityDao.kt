
package com.example.academicwrite.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.academicwrite.data.local.entity.ActivityEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ActivityDao {

    // Get all activities, newest first
    @Query("SELECT * FROM activities ORDER BY completedAt DESC")
    fun getAllActivities(): Flow<List<ActivityEntity>>

    // Get one activity by ID
    @Query("SELECT * FROM activities WHERE activityId = :activityId")
    suspend fun getActivityById(activityId: Int): ActivityEntity?

    // Insert one activity
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertActivity(activity: ActivityEntity)

    // Insert multiple activities
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertActivities(activities: List<ActivityEntity>)

    // Get total number of activities
    @Query("SELECT COUNT(*) FROM activities")
    fun getActivityCount(): Flow<Int>

    // Get total correct answers
    @Query("SELECT SUM(score) FROM activities")
    fun getTotalScore(): Flow<Int?>

    // Get total questions
    @Query("SELECT SUM(totalQuestions) FROM activities")
    fun getTotalQuestions(): Flow<Int?>

    // Delete one activity
    @Delete
    suspend fun deleteActivity(activity: ActivityEntity)

    // Delete all activities
    @Query("DELETE FROM activities")
    suspend fun deleteAllActivities()
}
