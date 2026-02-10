package shemees.dev.gameio.presentation.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.koin.compose.viewmodel.koinViewModel
import shemees.dev.gameio.design_system.Theme
import shemees.dev.gameio.presentation.feature.home.components.GameCard
import shemees.dev.gameio.presentation.feature.home.components.GenresRow

@Composable
fun HomeScreen(homeViewModel: HomeViewModel = koinViewModel()) {
    val uiState by homeViewModel.uiState.collectAsState()
    HomeScreenContent(state = uiState, onEvent = homeViewModel::handleIntent)
}

@Composable
fun HomeScreenContent(state: HomeUiState, onEvent: (HomeIntent) -> Unit) {
    when {
        state.isLoading -> CircularProgressIndicator()
        state.error != null -> Text("Error: ${state.error}")
        else -> LazyColumn(
            verticalArrangement = Arrangement.spacedBy(2.dp),
            modifier = Modifier
                .fillMaxSize()
                .background(color = Theme.color.primary),
            contentPadding = WindowInsets.statusBars.asPaddingValues()
        ) {
            item {
                GenresRow(
                    genres = state.genres,
                    onGenreSelected = { onEvent(HomeIntent.SelectGenre(it)) })
            }
            items(state.games) {
                GameCard(it)
            }
        }
    }
}
