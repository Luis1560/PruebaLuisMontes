package com.example.pruebaluismontes.ui.detail

import com.example.pruebaluismontes.domain.model.CharacterModel
import com.example.pruebaluismontes.domain.model.EpisodeModel

sealed interface DetailUiState {
    data object Loading : DetailUiState

    data class Success(
        val character: CharacterModel,
    val episodes: List<EpisodeModel>
    ) : DetailUiState

    data class Error(val message: String) : DetailUiState
}
