package shemees.dev.gameio.presentation.presentation.mappers

import shemees.dev.gameio.presentation.domain.entity.Genre
import shemees.dev.gameio.presentation.presentation.feature.home.GenreUiState


fun Genre.toGenreUiState(): GenreUiState {
    return GenreUiState(
        id = this.id,
        name = this.name
    )
}
