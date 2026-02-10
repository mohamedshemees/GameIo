package shemees.dev.gameio.presentation.mappers

import shemees.dev.gameio.domain.entity.Genre
import shemees.dev.gameio.presentation.feature.home.GenreUiState

fun Genre.toGenreUiState(): GenreUiState {
    return GenreUiState(
        id = this.id,
        name = this.name
    )
}
