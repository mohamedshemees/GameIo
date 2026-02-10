package shemees.dev.gameio.presentation.feature.home

data class HomeUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val games: List<GameUiState> = emptyList(),
    val genres: List<GenreUiState> = emptyList(),
    val searchQuery: String = ""
)
