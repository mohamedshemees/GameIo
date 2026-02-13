package shemees.dev.gameio.data.mappers

import shemees.dev.gameio.data.dto.GenreDto
//import shemees.dev.gameio.data.local.model.GenreEntity
import shemees.dev.gameio.domain.entity.Genre

fun GenreDto.toGenre(): Genre {
    return Genre(
        id = this.id.toString(),
        name = this.name.orEmpty()
    )
}

//fun GenreDto.toGenreEntity(): GenreEntity {
//    return GenreEntity(
//        id = this.id.toString(),
//        name = this.name.orEmpty()
//    )
//}
//
//fun GenreEntity.toGenre(): Genre {
//    return Genre(
//        id = this.id,
//        name = this.name
//    )
//}
