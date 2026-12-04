package com.example.pruebaluismontes.ui.characters

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pruebaluismontes.domain.repository.CharacterRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharactersViewModel @Inject constructor(
    private val repository: CharacterRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow<CharactersUiState>(CharactersUiState.Loading)
    private var currentPage = 1
    val uiState: StateFlow<CharactersUiState> = _uiState.asStateFlow()

    init {
        loadCharacters()
    }

    private fun loadCharacters() {
        viewModelScope.launch {
            _uiState.value = CharactersUiState.Loading
            try {
                val page = repository.getCharacters(page = 1)
                _uiState.value = CharactersUiState.Success(page.characters, page.hasNextPage)

            } catch (e: Exception) {
                _uiState.value = CharactersUiState.Error(e.message ?: "Error desconocido")
            }
        }
    }
    fun loadNextPage() {
        val current = _uiState.value as? CharactersUiState.Success ?: return
        if (!current.hasNextPage || current.isLoadingMore) return

        viewModelScope.launch {
            _uiState.value = current.copy(isLoadingMore = true, loadMoreError = false)

            try {
                val nextPage = currentPage + 1
                val page = repository.getCharacters(page = nextPage)
                currentPage = nextPage

                _uiState.value = CharactersUiState.Success(
                    characters = current.characters + page.characters,
                    hasNextPage = page.hasNextPage
                )
            } catch (e: Exception) {
                _uiState.value = current.copy(isLoadingMore = false, loadMoreError = true)
                Log.e("CharactersVM", "Error cargando página: ${e.message}")
            }
        }
    }
}