package com.example.academicwrite.data.repository

import com.example.academicwrite.data.remote.DictionaryApiService
import com.example.academicwrite.data.remote.model.DictionaryResponse

class DictionaryRepository(
    private val apiService: DictionaryApiService
) {

    // Search for a word using the Dictionary API
    suspend fun getWordDefinition(
        word: String
    ): List<DictionaryResponse> {

        val response = apiService.getWordDefinition(word)

        if (response.isSuccessful) {

            return response.body() ?: emptyList()

        } else {

            throw Exception(
                "Word not found. HTTP error: ${response.code()}"
            )
        }
    }
}
