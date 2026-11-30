
package com.example.academicwrite.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.academicwrite.data.remote.model.DictionaryResponse
import com.example.academicwrite.data.repository.DictionaryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DictionaryViewModel(
    private val repository: DictionaryRepository
) : ViewModel() {

    // Store dictionary search results
    private val _wordResult =
        MutableStateFlow<List<DictionaryResponse>>(emptyList())

    val wordResult: StateFlow<List<DictionaryResponse>> =
        _wordResult

    // Store loading status
    private val _isLoading = MutableStateFlow(false)

    val isLoading: StateFlow<Boolean> =
        _isLoading

    // Store error message
    private val _errorMessage = MutableStateFlow<String?>(null)

    val errorMessage: StateFlow<String?> =
        _errorMessage

    // Search for a word
    fun searchWord(word: String) {

        val searchTerm = word.trim()

        if (searchTerm.isBlank()) {
            _errorMessage.value = "Please enter a word."
            return
        }

        viewModelScope.launch {

            _isLoading.value = true
            _errorMessage.value = null
            _wordResult.value = emptyList()

            try {

                val result = repository.getWordDefinition(searchTerm)

                _wordResult.value = result

                if (result.isEmpty()) {
                    _errorMessage.value = "No definition found."
                }

            } catch (exception: Exception) {

                _errorMessage.value =
                    "Unable to find this word. Please check your spelling or internet connection."

            } finally {

                _isLoading.value = false
            }
        }
    }

    // Clear search results
    fun clearSearch() {
        _wordResult.value = emptyList()
        _errorMessage.value = null
        _isLoading.value = false
    }
}
