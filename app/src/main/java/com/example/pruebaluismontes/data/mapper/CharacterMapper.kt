package com.example.pruebaluismontes.data.mapper

import com.example.pruebaluismontes.data.remote.dto.CharacterDto
import com.example.pruebaluismontes.domain.model.CharacterModel

fun CharacterDto.toDomain(): CharacterModel {
    return CharacterModel(
        id = id,
        name = name,
        status = status,
        species = species,
        gender = gender,
        origin = origin.name,
        location = location.name,
        image = image,
        episodeIds = episode.map { url -> url.substringAfterLast("/").toInt() }
    )
}