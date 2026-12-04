package com.example.pruebaluismontes.data.remote

import retrofit2.http.Query
import com.example.pruebaluismontes.data.remote.dto.CharacterDto
import com.example.pruebaluismontes.data.remote.dto.CharacterResponseDto
import com.example.pruebaluismontes.data.remote.dto.EpisodeDto
import com.example.pruebaluismontes.data.remote.dto.InfoDto
import retrofit2.http.GET
import retrofit2.http.Path

interface RickAndMortyApi {
    @GET("character/{id}")
    suspend fun getCharacter(
        @Path("id") id: Int
    ): CharacterDto

    @GET("character")
    suspend fun getCharacters(
        @Query("page") page: Int,
        @Query("name") name: String? = null,
        @Query("status") status: String? = null,
        @Query("species") species: String? = null
    ): CharacterResponseDto

    @GET("episode/{id}")
    suspend fun getEpisode(@Path("id") id: Int): EpisodeDto

    @GET("episode/{ids}")
    suspend fun getEpisodes(@Path("ids") ids: String): List<EpisodeDto>

}