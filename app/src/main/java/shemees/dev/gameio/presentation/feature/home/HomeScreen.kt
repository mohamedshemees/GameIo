package shemees.dev.gameio.presentation.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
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
import shemees.dev.gameio.presentation.feature.home.components.NoResults
import shemees.dev.gameio.presentation.feature.home.components.SearchField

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
        else -> {
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier
                    .fillMaxSize()
                    .background(color = Theme.color.primary)
                    .padding(WindowInsets.statusBars.asPaddingValues())
            ) {
                Text(
                    text = "Game Discovery",
                    style = Theme.typography.heading.copy(color = Theme.color.secondaryTextColor),
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
                SearchField(
                    query = state.searchQuery,
                    onQueryChange = { onEvent(HomeIntent.Search(it)) },
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                if (state.games.isEmpty() && state.searchQuery.isNotEmpty()) {
                    NoResults(onClearFilters = { onEvent(HomeIntent.ClearSearch) })
                } else {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(16.dp),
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
        }
    }
}
