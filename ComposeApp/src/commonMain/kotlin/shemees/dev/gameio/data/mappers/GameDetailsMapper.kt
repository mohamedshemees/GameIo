package shemees.dev.gameio.presentation.data.mappers

import shemees.dev.gameio.presentation.data.dto.GameDetailsDto
import shemees.dev.gameio.presentation.data.dto.MovieDto
import shemees.dev.gameio.presentation.data.dto.ScreenshotDto
import shemees.dev.gameio.presentation.domain.entity.GameDetails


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
