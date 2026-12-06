package com.example.pruebaluismontes.ui.characters

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pruebaluismontes.domain.repository.CharacterRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.IOException
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

@HiltViewModel
class CharactersViewModel @Inject constructor(
    private val repository: CharacterRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow<CharactersUiState>(CharactersUiState.Loading)
    val uiState: StateFlow<CharactersUiState> = _uiState.asStateFlow()
    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    private val _status = MutableStateFlow<String?>(null)
    val status: StateFlow<String?> = _status.asStateFlow()

    private val _species = MutableStateFlow<String?>(null)
    val species: StateFlow<String?> = _species.asStateFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()
    private var currentPage = 1

    private var searchJob: Job? = null


    init {
        searchJob = viewModelScope.launch { loadCharacters() }
    }

    private suspend fun loadCharacters(showLoading: Boolean = true) {
        if (showLoading) _uiState.value = CharactersUiState.Loading
        try {
            currentPage = 1
            val page = repository.getCharacters(
                page = 1,
                name = _query.value.ifBlank { null },
                status = _status.value,
                species = _species.value
            )
            _uiState.value = CharactersUiState.Success(page.characters, page.hasNextPage)
        } catch (e: CancellationException) {
            throw e
        } catch (e: IOException) {
            Log.e("CharactersVM", "Sin conexión", e)
            _uiState.value = CharactersUiState.Error(
                "Sin conexión a internet.\nRevisa tu red e inténtalo de nuevo."
            )
        } catch (e: Exception) {
            Log.e("CharactersVM", "Error cargando personajes", e)
            _uiState.value = CharactersUiState.Error(
                "Ocurrió un error al cargar los personajes.\nInténtalo de nuevo."
            )
        }
    }

    fun loadNextPage() {
        val current = _uiState.value as? CharactersUiState.Success ?: return
        if (!current.hasNextPage || current.isLoadingMore) return

        viewModelScope.launch {
            _uiState.value = current.copy(isLoadingMore = true, loadMoreError = false)

            try {
                val nextPage = currentPage + 1
                val page = repository.getCharacters(
                    page = nextPage,
                    name = _query.value.ifBlank { null },
                    status = _status.value,
                    species = _species.value
                )
                currentPage = nextPage

                _uiState.value = CharactersUiState.Success(
                    characters = current.characters + page.characters,
                    hasNextPage = page.hasNextPage
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.value = current.copy(isLoadingMore = false, loadMoreError = true)
                Log.e("CharactersVM", "Error cargando página: ${e.message}")
            }
        }
    }

    fun onQueryChange(newQuery: String) {
        _query.value = newQuery
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(500)
            loadCharacters()
        }
    }

    fun onStatusSelected(value: String) {
        _status.value = if (_status.value == value) null else value
        retry()
    }

    fun onSpeciesSelected(value: String) {
        _species.value = if (_species.value == value) null else value
        retry()
    }

    fun retry() {
        searchJob?.cancel()
        searchJob = viewModelScope.launch { loadCharacters() }
    }

    fun refresh() {
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            _isRefreshing.value = true
            try {
                loadCharacters(showLoading = false)
            } finally {
                _isRefreshing.value = false
            }
        }
    }
}