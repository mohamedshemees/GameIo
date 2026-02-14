package shemees.dev.gameio.presentation.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import shemees.dev.gameio.presentation.domain.usecase.GetGamesListUseCase
import shemees.dev.gameio.presentation.domain.usecase.GetGenresUseCase
import shemees.dev.gameio.presentation.presentation.feature.home.GameUiState
import shemees.dev.gameio.presentation.presentation.feature.home.GenreUiState
import shemees.dev.gameio.presentation.presentation.feature.home.HomeIntent
import shemees.dev.gameio.presentation.presentation.feature.home.HomeUiState
import shemees.dev.gameio.presentation.presentation.mappers.toGameUiState
import shemees.dev.gameio.presentation.presentation.mappers.toGenreUiState


class HomeViewModel(
    private val getGamesListUseCase: GetGamesListUseCase,
    private val getGenresUseCase: GetGenresUseCase,
) : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState = _uiState.asStateFlow()

    private var _allGames: List<GameUiState> = emptyList()
    private var currentPage = 1

    init {
        handleIntent(HomeIntent.LoadGames)
        getGenres()
    }

    fun handleIntent(intent: HomeIntent) {
        when (intent) {
            is HomeIntent.LoadGames -> getGames()
            is HomeIntent.SelectGenre -> selectGenre(intent.genre)
            is HomeIntent.Search -> onSearchQueryChanged(intent.query)
            is HomeIntent.ClearSearch -> clearSearch()
            is HomeIntent.Retry -> getGames(uiState.value.genres.filter { it.isSelected }.map { it.id })
            is HomeIntent.LoadNext -> loadMoreGames()
        }
    }

    private fun onSearchQueryChanged(query: String) {
        val filteredGames = _allGames.filter {
            it.name.contains(query, ignoreCase = true)
        }
        reduce { HomeUiState(searchQuery = query, games = filteredGames) }
    }

    private fun clearSearch() {
        reduce { HomeUiState(searchQuery = "", games = _allGames) }
    }

    private fun getGames(genres: List<String>? = null, page: Int = 1) {
        viewModelScope.launch {
            reduce { HomeUiState(isLoading = true, error = null) }
            try {
                val genresQueryParam = genres?.takeIf { it.isNotEmpty() }?.joinToString(",")
                val games = getGamesListUseCase(page, 20, genresQueryParam).map { it.toGameUiState() }
                _allGames = if (page == 1) {
                    games
                } else {
                    _allGames + games
                }
                reduce {
                    HomeUiState(
                        isLoading = false,
                        games = _allGames,
                        endReached = games.isEmpty()
                    )
                }
                onSearchQueryChanged(uiState.value.searchQuery)
                currentPage = page
            } catch (e: Exception) {
                reduce { HomeUiState(isLoading = false, error = e.message) }
            }
        }
    }

    private fun loadMoreGames() {
        if (uiState.value.endReached) return
        getGames(uiState.value.genres.filter { it.isSelected }.map { it.id }, currentPage + 1)
    }

    private fun getGenres() {
        viewModelScope.launch {
            try {
                val genres = getGenresUseCase().map { it.toGenreUiState() }
                reduce { HomeUiState(genres = genres) }
            } catch (e: Exception) {
                reduce { HomeUiState(error = e.message) }
            }
        }
    }

    private fun selectGenre(genre: GenreUiState) {
        val updatedGenres = _uiState.value.genres.map {
            if (it.id == genre.id) {
                it.copy(isSelected = !it.isSelected)
            } else {
                it
            }
        }
        reduce { HomeUiState(genres = updatedGenres) }

        val selectedGenreIds = updatedGenres.filter { it.isSelected }.map { it.id }
        getGames(genres = selectedGenreIds)
    }

    private fun reduce(reduce: HomeUiState.() -> HomeUiState) {
        _uiState.update { it.reduce() }
    }
}
