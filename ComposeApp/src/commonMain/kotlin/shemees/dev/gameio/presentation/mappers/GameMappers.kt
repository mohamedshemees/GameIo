package shemees.dev.gameio.presentation.presentation.mappers

import shemees.dev.gameio.presentation.domain.entity.Game
import shemees.dev.gameio.presentation.presentation.feature.home.GameUiState


fun Game.toGameUiState(): GameUiState {
    //val ratingFormat = DecimalFormat("#.0")
    return GameUiState(
        id = this.id,
        name = this.name,
        image = this.image,
        rating = "String.format ",
        reviews = "${this.reviewsCount} reviews"
    )
}
