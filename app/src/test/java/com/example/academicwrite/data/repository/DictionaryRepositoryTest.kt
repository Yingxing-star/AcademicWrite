package com.example.academicwrite.data.repository

import com.example.academicwrite.data.remote.DictionaryApiService
import com.example.academicwrite.data.remote.model.DictionaryResponse
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import retrofit2.Response

class DictionaryRepositoryTest {

    private lateinit var apiService: DictionaryApiService
    private lateinit var repository: DictionaryRepository

    @Before
    fun setup() {
        apiService = mockk()
        repository = DictionaryRepository(apiService)
    }

    @Test
    fun getWordDefinitionReturnsDataWhenApiSucceeds() = runTest {

        val expectedResult = listOf(
            DictionaryResponse(
                word = "hello"
            )
        )

        coEvery {
            apiService.getWordDefinition("hello")
        } returns Response.success(expectedResult)

        val actualResult =
            repository.getWordDefinition("hello")

        assertEquals(expectedResult, actualResult)
    }

    @Test
    fun getWordDefinitionThrowsExceptionWhenApiFails() = runTest {

        coEvery {
            apiService.getWordDefinition("unknownword")
        } returns Response.error(
            404,
            "Not Found".toResponseBody(
                "text/plain".toMediaType()
            )
        )

        try {
            repository.getWordDefinition("unknownword")
            assertTrue("Expected an exception", false)
        } catch (exception: Exception) {
            assertEquals(
                "Word not found. HTTP error: 404",
                exception.message
            )
        }
    }

    @Test
    fun getWordDefinitionReturnsEmptyListWhenResponseBodyIsNull() = runTest {

        coEvery {
            apiService.getWordDefinition("hello")
        } returns Response.success<List<DictionaryResponse>>(null)

        val result =
            repository.getWordDefinition("hello")

        assertTrue(result.isEmpty())
    }
}
