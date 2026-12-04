package com.example.pruebaluismontes.data.repository

import com.example.pruebaluismontes.data.local.dao.FavoriteCharacterDao
import com.example.pruebaluismontes.data.mapper.toDomain
import com.example.pruebaluismontes.data.mapper.toEntity
import com.example.pruebaluismontes.domain.model.CharacterModel
import com.example.pruebaluismontes.domain.repository.FavoritesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class FavoritesRepositoryImpl @Inject constructor(
    private val dao: FavoriteCharacterDao
) : FavoritesRepository {

    override fun getFavorites(): Flow<List<CharacterModel>> {
        return dao.getAll().map { entities ->
            entities.map { entity -> entity.toDomain() }
        }
    }

    override fun isFavorite(id: Int): Flow<Boolean> {
        return dao.isFavorite(id)
    }

    override suspend fun addFavorite(character: CharacterModel) {
        dao.insert(character.toEntity())
    }

    override suspend fun removeFavorite(id: Int) {
        dao.deleteById(id)
    }
}