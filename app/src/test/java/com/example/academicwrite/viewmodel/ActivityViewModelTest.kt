package com.example.academicwrite.viewmodel

import com.example.academicwrite.data.local.entity.ActivityEntity
import com.example.academicwrite.data.repository.ActivityRepository
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ActivityViewModelTest {

    private lateinit var repository: ActivityRepository
    private lateinit var viewModel: ActivityViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(UnconfinedTestDispatcher())

        repository = mockk(relaxed = true)

        every {
            repository.getAllActivities()
        } returns flowOf(emptyList())

        every {
            repository.getActivityCount()
        } returns flowOf(0)

        every {
            repository.getTotalScore()
        } returns flowOf(0)

        every {
            repository.getTotalQuestions()
        } returns flowOf(0)

        viewModel = ActivityViewModel(repository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun insertActivityCallsRepository() = runTest {

        val activity = ActivityEntity(
            activityName = "Essay Practice",
            score = 8,
            totalQuestions = 10
        )

        viewModel.insertActivity(activity)

        coVerify(exactly = 1) {
            repository.insertActivity(activity)
        }
    }

    @Test
    fun deleteActivityCallsRepository() = runTest {

        val activity = ActivityEntity(
            activityId = 1,
            activityName = "Essay Practice",
            score = 8,
            totalQuestions = 10
        )

        viewModel.deleteActivity(activity)

        coVerify(exactly = 1) {
            repository.deleteActivity(activity)
        }
    }

    @Test
    fun deleteAllActivitiesCallsRepository() = runTest {

        viewModel.deleteAllActivities()

        coVerify(exactly = 1) {
            repository.deleteAllActivities()
        }
    }

    @Test
    fun activityStateFlowsHaveInitialValues() = runTest {

        assertEquals(emptyList<ActivityEntity>(), viewModel.activities.value)
        assertEquals(0, viewModel.activityCount.value)
        assertEquals(0, viewModel.totalScore.value)
        assertEquals(0, viewModel.totalQuestions.value)
    }
}
