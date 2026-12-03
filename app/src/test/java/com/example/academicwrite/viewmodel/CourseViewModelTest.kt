package com.example.academicwrite.viewmodel

import com.example.academicwrite.data.local.entity.CourseEntity
import com.example.academicwrite.data.repository.CourseRepository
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
class CourseViewModelTest {

    private lateinit var repository: CourseRepository
    private lateinit var viewModel: CourseViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(UnconfinedTestDispatcher())

        repository = mockk(relaxed = true)
        viewModel = CourseViewModel(repository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun initializeCoursesIfEmptyInsertsSixDefaultCourses() = runTest {

        every {
            repository.getAllCourses()
        } returns flowOf(emptyList())

        viewModel.initializeCoursesIfEmpty()

        coVerify(exactly = 1) {
            repository.insertCourses(
                match { courses ->
                    courses.size == 6 &&
                            courses.any {
                                it.title == "Essay Structure"
                            }
                }
            )
        }
    }

    @Test
    fun initializeCoursesDoesNotInsertWhenCoursesAlreadyExist() = runTest {

        val existingCourses = listOf(
            CourseEntity(
                courseId = 1,
                title = "Existing Course",
                description = "Existing course description",
                progress = 50
            )
        )

        every {
            repository.getAllCourses()
        } returns flowOf(existingCourses)

        viewModel.initializeCoursesIfEmpty()

        coVerify(exactly = 0) {
            repository.insertCourses(any())
        }
    }

    @Test
    fun resetAllCourseProgressCallsRepository() = runTest {

        viewModel.resetAllCourseProgress()

        coVerify(exactly = 1) {
            repository.resetAllCourseProgress()
        }
    }
}
