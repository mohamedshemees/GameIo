package shemees.dev.gameio.data.mappers

import shemees.dev.gameio.data.dto.GameDto
//import shemees.dev.gameio.data.local.model.GameEntity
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
//fun GameDto.toEntity(): GameEntity {
//    return GameEntity(
//        id = this.id ?: 0,
//        name = this.name.orEmpty(),
//        backgroundImage = this.backgroundImage.orEmpty(),
//        rating = this.rating ?: 0.0,
//        reviewsCount = this.reviewsCount ?: 0
//    )
//}
//
//fun GameEntity.toDomain(): Game {
//    return Game(
//        id = this.id,
//        name = this.name,
//        image = this.backgroundImage,
//        description = "",
//        rating = this.rating,
//        reviewsCount = this.reviewsCount
//    )
//}

