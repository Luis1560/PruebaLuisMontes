package com.example.pruebaluismontes.data.mapper

import com.example.pruebaluismontes.data.remote.dto.EpisodeDto
import com.example.pruebaluismontes.domain.model.EpisodeModel

fun EpisodeDto.toDomain(): EpisodeModel {
    return EpisodeModel(
        id = id,
        name = name,
        code = episode,
        airDate = airDate
    )
}