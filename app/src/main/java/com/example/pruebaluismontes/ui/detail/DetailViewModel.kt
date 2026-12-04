package com.example.pruebaluismontes.ui.detail

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pruebaluismontes.domain.repository.CharacterRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.IOException
import kotlin.coroutines.cancellation.CancellationException

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val repository: CharacterRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val characterId: Int = checkNotNull(savedStateHandle["characterId"])

    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    init {
        loadDetail()
    }

    fun loadDetail() {
        viewModelScope.launch {
            _uiState.value = DetailUiState.Loading
            try {
                val character = repository.getCharacter(id = characterId)
                val episodes = repository.getEpisodes(character.episodeIds)
                _uiState.value = DetailUiState.Success(
                    character = character,
                    episodes = episodes
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: IOException) {
                _uiState.value = DetailUiState.Error(
                    "Sin conexión a internet.\nRevisa tu red e inténtalo de nuevo."
                )
            } catch (e: Exception) {
                Log.e("DetailVM", "Error cargando detalle", e)
                _uiState.value = DetailUiState.Error(
                    "Ocurrió un error al cargar el personaje.\nInténtalo de nuevo."
                )
            }
        }
    }
}