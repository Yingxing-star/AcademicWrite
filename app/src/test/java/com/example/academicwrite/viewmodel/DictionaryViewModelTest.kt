package com.example.academicwrite.viewmodel

import com.example.academicwrite.data.remote.model.Definition
import com.example.academicwrite.data.remote.model.DictionaryResponse
import com.example.academicwrite.data.remote.model.Meaning
import com.example.academicwrite.data.repository.DictionaryRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class DictionaryViewModelTest {

    private lateinit var repository: DictionaryRepository
    private lateinit var viewModel: DictionaryViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(UnconfinedTestDispatcher())

        repository = mockk()
        viewModel = DictionaryViewModel(repository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun searchWordReturnsDefinitionSuccessfully() = runTest {

        val testResult = listOf(
            DictionaryResponse(
                word = "hello",
                phonetic = "/həˈləʊ/",
                meanings = listOf(
                    Meaning(
                        partOfSpeech = "noun",
                        definitions = listOf(
                            Definition(
                                definition = "A greeting.",
                                example = "Hello, how are you?"
                            )
                        )
                    )
                )
            )
        )

        coEvery {
            repository.getWordDefinition("hello")
        } returns testResult

        viewModel.searchWord("hello")

        assertEquals(testResult, viewModel.wordResult.value)
        assertEquals(null, viewModel.errorMessage.value)
        assertEquals(false, viewModel.isLoading.value)
    }

    @Test
    fun searchWordWithEmptyInputShowsError() = runTest {

        viewModel.searchWord("")

        assertEquals(
            "Please enter a word.",
            viewModel.errorMessage.value
        )

        assertTrue(viewModel.wordResult.value.isEmpty())
    }

    @Test
    fun searchWordWithApiFailureShowsError() = runTest {

        coEvery {
            repository.getWordDefinition("unknownword")
        } throws Exception("Network error")

        viewModel.searchWord("unknownword")

        assertEquals(
            "Unable to find this word. Please check your spelling or internet connection.",
            viewModel.errorMessage.value
        )

        assertTrue(viewModel.wordResult.value.isEmpty())
        assertEquals(false, viewModel.isLoading.value)
    }
}
