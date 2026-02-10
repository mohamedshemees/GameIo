package shemees.dev.gameio.presentation.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import shemees.dev.gameio.domain.usecase.GetGamesListUseCase
import shemees.dev.gameio.domain.usecase.GetGenresUseCase
import shemees.dev.gameio.presentation.mappers.toGameUiState
import shemees.dev.gameio.presentation.mappers.toGenreUiState

class HomeViewModel(
    private val getGamesListUseCase: GetGamesListUseCase,
    private val getGenresUseCase: GetGenresUseCase,
) : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState = _uiState.asStateFlow()

    init {
        handleIntent(HomeIntent.LoadGames)
        getGenres()
    }

    fun handleIntent(intent: HomeIntent) {
        when (intent) {
            is HomeIntent.LoadGames -> getGames()
            is HomeIntent.SelectGenre -> selectGenre(intent.genre)
            else -> {}
        }
    }

    private fun getGames() {
        viewModelScope.launch {
            reduce { copy(isLoading = true) }
            try {
                val games = getGamesListUseCase(1, 20).map { it.toGameUiState() }
                reduce { copy(isLoading = false, games = games) }
            } catch (e: Exception) {
                reduce { copy(isLoading = false, error = e.message) }
            }
        }
    }

    private fun getGenres() {
        viewModelScope.launch {
            try {
                val genres = getGenresUseCase().map { it.toGenreUiState() }
                reduce { copy(genres = genres) }
            } catch (e: Exception) {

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
        reduce { copy(genres = updatedGenres) }
    }

    private fun reduce(reduce: HomeUiState.() -> HomeUiState) {
        _uiState.update { it.reduce() }
    }
}
