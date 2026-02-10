package shemees.dev.gameio.presentation.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import shemees.dev.gameio.domain.entity.Game
import shemees.dev.gameio.domain.usecase.GetGamesListUseCase

class HomeViewModel(
    private val getGamesListUseCase: GetGamesListUseCase
) : ViewModel() {

}