package shemees.dev.gameio.data.mappers

import shemees.dev.gameio.data.dto.GameDetailsDto
import shemees.dev.gameio.data.dto.MovieDto
import shemees.dev.gameio.data.dto.ScreenshotDto
import shemees.dev.gameio.domain.entity.GameDetails

fun GameDetailsDto.toGameDetails(
    screenshots: List<ScreenshotDto>,
    movies: List<MovieDto>
): GameDetails {
    return GameDetails(
        name = this.name.orEmpty(),
        description = this.description.orEmpty(),
        released = this.released.orEmpty(),
        rating = this.rating ?: 0.0,
        screenshots = screenshots.mapNotNull { it.image },
        movies = movies.mapNotNull { it.data?.movie }
    )
}
