package shemees.dev.gameio.presentation.feature.game_details

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import shemees.dev.gameio.presentation.domain.usecase.GetGameDetailsUseCase
import shemees.dev.gameio.presentation.presentation.feature.game_details.GameDetailsIntent
import shemees.dev.gameio.presentation.presentation.feature.game_details.GameDetailsUiState
import shemees.dev.gameio.presentation.presentation.mappers.toGameDetailsUiState

class GameDetailsViewModel(
    private val getGameDetailsUseCase: GetGameDetailsUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _uiState = MutableStateFlow(GameDetailsUiState())
    val uiState = _uiState.asStateFlow()

    private val gameId: Int = savedStateHandle.get<Int>("gameId")!!

    init {
        handleIntent(GameDetailsIntent.Retry)
    }

    fun handleIntent(intent: GameDetailsIntent) {
        when (intent) {
            is GameDetailsIntent.Retry -> getGameDetails()
        }
    }

    private fun getGameDetails() {
        viewModelScope.launch {
            reduce { GameDetailsUiState(isLoading = true, error = null) }
            try {
                val gameDetails = getGameDetailsUseCase(gameId).toGameDetailsUiState()
                reduce {
                    GameDetailsUiState(
                        isLoading = false,
                        error = null,
                        name = gameDetails.name,
                        description = gameDetails.description,
                        released = gameDetails.released,
                        rating = gameDetails.rating,
                        screenshots = gameDetails.screenshots,
                        movies = gameDetails.movies
                    )
                }
            } catch (e: Exception) {
                reduce { GameDetailsUiState(isLoading = false, error = e.message) }
            }
        }
    }

    private fun reduce(reduce: GameDetailsUiState.() -> GameDetailsUiState) {
        _uiState.update { it.reduce() }
    }
}
