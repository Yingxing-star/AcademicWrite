package com.example.academicwrite.ui.screens

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import com.example.academicwrite.viewmodel.DictionaryViewModel
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.flow.MutableStateFlow
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class VocabularyScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private lateinit var viewModel: DictionaryViewModel

    @Before
    fun setup() {
        viewModel = mockk(relaxed = true)

        every { viewModel.wordResult } returns
                MutableStateFlow(emptyList())

        every { viewModel.isLoading } returns
                MutableStateFlow(false)

        every { viewModel.errorMessage } returns
                MutableStateFlow(null)

        composeTestRule.setContent {
            VocabularyScreen(viewModel = viewModel)
        }
    }

    @Test
    fun vocabularyTitleIsDisplayed() {
        composeTestRule
            .onNodeWithText("Academic Vocabulary")
            .assertIsDisplayed()
    }

    @Test
    fun descriptionIsDisplayed() {
        composeTestRule
            .onNodeWithText(
                "Search for English words and learn their meanings."
            )
            .assertIsDisplayed()
    }

    @Test
    fun searchButtonIsDisplayed() {
        composeTestRule
            .onNodeWithText("Search")
            .assertIsDisplayed()
    }

    @Test
    fun userCanEnterEnglishWord() {
        composeTestRule
            .onNode(hasSetTextAction())
            .performTextInput("computer")

        composeTestRule
            .onNodeWithText("Enter an English word")
            .performTextInput("computer")
    }

    @Test
    fun clickingSearchCallsViewModel() {
        composeTestRule
            .onNode(hasSetTextAction())
            .performTextInput("computer")

        composeTestRule
            .onNodeWithText("Search")
            .performClick()

        verify(exactly = 1) {
            viewModel.searchWord("computer")
        }
    }
}
