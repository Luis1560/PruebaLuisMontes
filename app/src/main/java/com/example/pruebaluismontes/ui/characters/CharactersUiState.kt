package com.example.pruebaluismontes.ui.characters

import com.example.pruebaluismontes.domain.model.CharacterModel

sealed interface CharactersUiState {
    data object Loading : CharactersUiState

    data class Success(
        val characters: List<CharacterModel>,
        val hasNextPage: Boolean,
        val isLoadingMore: Boolean = false,
        val loadMoreError: Boolean = false
    ) : CharactersUiState

    data class Error(val message: String) : CharactersUiState
}