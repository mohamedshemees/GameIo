package shemees.dev.gameio.presentation.presentation.feature.home

sealed class HomeIntent {
    data object LoadGames : HomeIntent()
    data object Retry : HomeIntent()
    data class SelectGenre(val genre: GenreUiState) : HomeIntent()
    data object LoadNext : HomeIntent()
    data class Search(val query: String) : HomeIntent()
    data object ClearSearch : HomeIntent()
}
