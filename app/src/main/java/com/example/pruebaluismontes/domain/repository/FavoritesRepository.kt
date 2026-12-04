package com.example.pruebaluismontes.domain.repository

import com.example.pruebaluismontes.domain.model.CharacterModel
import kotlinx.coroutines.flow.Flow

interface FavoritesRepository {
    fun getFavorites(): Flow<List<CharacterModel>>
    fun isFavorite(id: Int): Flow<Boolean>
    suspend fun addFavorite(character: CharacterModel)
    suspend fun removeFavorite(id: Int)
}