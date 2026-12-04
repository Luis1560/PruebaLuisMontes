package com.example.pruebaluismontes.data.repository

import com.example.pruebaluismontes.data.mapper.toDomain
import com.example.pruebaluismontes.data.remote.RickAndMortyApi
import com.example.pruebaluismontes.domain.model.CharacterModel
import com.example.pruebaluismontes.domain.model.CharacterPage
import com.example.pruebaluismontes.domain.model.EpisodeModel
import com.example.pruebaluismontes.domain.repository.CharacterRepository
import retrofit2.HttpException
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(
    private val api: RickAndMortyApi
) : CharacterRepository {
    override suspend fun getCharacter(id: Int): CharacterModel {
        return api.getCharacter(id).toDomain()
    }

    override suspend fun getCharacters(
        page: Int,
        name: String?,
        status: String?,
        species: String?
    ): CharacterPage {
        return try {
            val response = api.getCharacters(page, name, status, species)
            CharacterPage(
                characters = response.results.map { dto -> dto.toDomain() },
                hasNextPage = response.info.next != null
            )
        } catch (e: HttpException) {
            if (e.code() == 404) {
                CharacterPage(characters = emptyList(), hasNextPage = false)
            } else {
                throw e
            }
        }
    }

    override suspend fun getEpisodes(ids: List<Int>): List<EpisodeModel> {
        return when (ids.size) {
            0 -> emptyList()
            1 -> listOf(api.getEpisode(ids.first()).toDomain())
            else -> api.getEpisodes(ids.joinToString(",")).map { dto ->
                dto.toDomain()
            }
        }
    }
}


