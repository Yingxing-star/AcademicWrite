package com.example.academicwrite.viewmodel

import com.example.academicwrite.data.repository.ActivityRepository
import com.example.academicwrite.data.repository.CourseRepository
import com.example.academicwrite.data.repository.SettingsRepository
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
class SettingsViewModelTest {

    private lateinit var settingsRepository: SettingsRepository
    private lateinit var activityRepository: ActivityRepository
    private lateinit var courseRepository: CourseRepository
    private lateinit var viewModel: SettingsViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(UnconfinedTestDispatcher())

        settingsRepository = mockk(relaxed = true)
        activityRepository = mockk(relaxed = true)
        courseRepository = mockk(relaxed = true)

        every {
            settingsRepository.soundEnabled
        } returns flowOf(true)

        every {
            settingsRepository.difficulty
        } returns flowOf("Beginner")

        every {
            settingsRepository.largeText
        } returns flowOf(false)

        viewModel = SettingsViewModel(
            settingsRepository,
            activityRepository,
            courseRepository
        )
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun soundEnabledHasCorrectInitialValue() = runTest {
        assertEquals(true, viewModel.soundEnabled.value)
    }

    @Test
    fun difficultyHasCorrectInitialValue() = runTest {
        assertEquals("Beginner", viewModel.difficulty.value)
    }

    @Test
    fun largeTextHasCorrectInitialValue() = runTest {
        assertEquals(false, viewModel.largeText.value)
    }

    @Test
    fun updateSoundEnabledCallsRepository() = runTest {

        viewModel.updateSoundEnabled(false)

        coVerify(exactly = 1) {
            settingsRepository.updateSoundEnabled(false)
        }
    }

    @Test
    fun updateDifficultyCallsRepository() = runTest {

        viewModel.updateDifficulty("Advanced")

        coVerify(exactly = 1) {
            settingsRepository.updateDifficulty("Advanced")
        }
    }

    @Test
    fun updateLargeTextCallsRepository() = runTest {

        viewModel.updateLargeText(true)

        coVerify(exactly = 1) {
            settingsRepository.updateLargeText(true)
        }
    }

    @Test
    fun clearLearningRecordsClearsActivitiesAndResetsCourses() = runTest {

        var callbackCalled = false

        viewModel.clearLearningRecords {
            callbackCalled = true
        }

        coVerify(exactly = 1) {
            activityRepository.deleteAllActivities()
        }

        coVerify(exactly = 1) {
            courseRepository.resetAllCourseProgress()
        }

        assertEquals(true, callbackCalled)
    }
}
