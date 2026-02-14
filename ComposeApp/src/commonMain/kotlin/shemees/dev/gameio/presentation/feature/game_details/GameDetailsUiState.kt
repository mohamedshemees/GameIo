package shemees.dev.gameio.presentation.presentation.feature.game_details

data class GameDetailsUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val name: String = "",
    val description: String = "",
    val released: String = "",
    val rating: String = "",
    val screenshots: List<String> = emptyList(),
    val movies: List<String> = emptyList()
)
