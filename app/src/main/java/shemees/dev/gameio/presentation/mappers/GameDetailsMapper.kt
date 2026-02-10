package shemees.dev.gameio.presentation.mappers

import shemees.dev.gameio.domain.entity.GameDetails
import shemees.dev.gameio.presentation.feature.game_details.GameDetailsUiState
import java.text.DecimalFormat

fun GameDetails.toGameDetailsUiState(): GameDetailsUiState {
    val ratingFormat = DecimalFormat("#.0")
    return GameDetailsUiState(
        name = this.name,
        description = this.description,
        released = this.released,
        rating = ratingFormat.format(this.rating),
        screenshots = this.screenshots,
        movies = this.movies
    )
}
