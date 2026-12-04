package com.example.pruebaluismontes.data.mapper

import com.example.pruebaluismontes.data.local.entity.FavoriteCharacterEntity
import com.example.pruebaluismontes.domain.model.CharacterModel

fun CharacterModel.toEntity(): FavoriteCharacterEntity {
    return FavoriteCharacterEntity(
        id = id,
        name = name,
        status = status,
        species = species,
        gender = gender,
        origin = origin,
        location = location,
        image = image,
        episodeIds = episodeIds.joinToString(",")
    )
}

fun FavoriteCharacterEntity.toDomain(): CharacterModel {
    return CharacterModel(
        id = id,
        name = name,
        status = status,
        species = species,
        gender = gender,
        origin = origin,
        location = location,
        image = image,
        episodeIds = episodeIds
            .split(",")
            .filter { it.isNotBlank() }
            .map { it.toInt() }
    )
}