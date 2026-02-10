package shemees.dev.gameio.presentation.mappers

import shemees.dev.gameio.domain.entity.Game
import shemees.dev.gameio.presentation.feature.home.GameUiState
import java.text.DecimalFormat

fun Game.toGameUiState(): GameUiState {
    val ratingFormat = DecimalFormat("#.0")
    return GameUiState(
        id = this.id,
        name = this.name,
        image = this.image,
        rating = ratingFormat.format(this.rating),
        reviews = "${this.reviewsCount} reviews"
    )
}
