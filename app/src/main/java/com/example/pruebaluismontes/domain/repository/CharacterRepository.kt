package com.example.pruebaluismontes.domain.repository

import com.example.pruebaluismontes.domain.model.CharacterModel
import com.example.pruebaluismontes.domain.model.CharacterPage
import com.example.pruebaluismontes.domain.model.EpisodeModel

interface CharacterRepository {
    suspend fun getCharacter(id: Int): CharacterModel

    suspend fun getCharacters(
        page: Int,
        name: String? = null,
        status: String? = null,
        species: String? = null
    ): CharacterPage

    suspend fun getEpisodes(ids: List<Int>): List<EpisodeModel>
}