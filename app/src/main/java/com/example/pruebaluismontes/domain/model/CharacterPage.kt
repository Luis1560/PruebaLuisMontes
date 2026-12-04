package com.example.pruebaluismontes.domain.model

data class CharacterPage(
    val characters: List<CharacterModel>,
    val hasNextPage: Boolean
)
