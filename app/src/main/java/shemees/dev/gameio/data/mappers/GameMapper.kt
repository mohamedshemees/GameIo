package shemees.dev.gameio.data.mappers

import shemees.dev.gameio.data.dto.GameDto
import shemees.dev.gameio.domain.entity.Game

fun GameDto.toDomain(): Game {
    return Game(
        id = id ?: 0,
        name = name ?: "",
        image = backgroundImage ?: "",
        description = "",
        rating = rating ?:0.0,
        reviewsCount = reviewsCount ?: 0
    )
}
