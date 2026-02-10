package shemees.dev.gameio.presentation.feature.game_details

sealed class GameDetailsIntent {
    data object Retry : GameDetailsIntent()
}
