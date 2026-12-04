package com.example.pruebaluismontes.ui.characters

import com.example.pruebaluismontes.domain.model.CharacterModel

sealed interface CharactersUiState {
    data object Loading : CharactersUiState

    data class Success(val characters: List<CharacterModel>) : CharactersUiState

    data class Error(val message: String) : CharactersUiState

}