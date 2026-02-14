package shemees.dev.gameio.presentation.feature.home

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import org.koin.compose.viewmodel.koinViewModel
import shemees.dev.designsystem.GIOTheme

import shemees.dev.gameio.presentation.feature.home.components.SearchField
import shemees.dev.gameio.presentation.presentation.feature.home.HomeIntent
import shemees.dev.gameio.presentation.presentation.feature.home.HomeUiState
import shemees.dev.gameio.presentation.presentation.feature.home.components.ErrorState
import shemees.dev.gameio.presentation.feature.home.components.GameCard
import shemees.dev.gameio.presentation.presentation.feature.home.components.GenresRow
import shemees.dev.gameio.presentation.presentation.feature.home.components.NoResults

@Composable
fun HomeScreen(homeViewModel: HomeViewModel = koinViewModel(), onGameClick: (Int) -> Unit) {
    val uiState by homeViewModel.uiState.collectAsState()
    HomeScreenContent(state = uiState, onEvent = homeViewModel::handleIntent, onGameClick = onGameClick)
}

@Composable
fun HomeScreenContent(
    state: HomeUiState,
    onEvent: (HomeIntent) -> Unit,
    onGameClick: (Int) -> Unit
) {
    val listState = rememberLazyListState()

    when {
        state.isLoading && state.games.isEmpty() -> HomeScreenLoading()
        state.error != null -> {
            ErrorState(onRetry = { onEvent(HomeIntent.Retry) })
        }
        else -> {
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier
                    .fillMaxSize()
                    .background(color = GIOTheme.color.primary)
                    .padding(WindowInsets.statusBars.asPaddingValues())
            ) {
                Text(
                    text = "Game Discovery",
                    style = GIOTheme.typography.heading.copy(color = GIOTheme.color.secondaryTextColor),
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
                        state = listState,
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                    ) {
                        item {
                            GenresRow(
                                genres = state.genres,
                                onGenreSelected = { onEvent(HomeIntent.SelectGenre(it)) })
                        }
                        items(state.games, key = { it.id }) {
                            Box(modifier = Modifier.clickable { onGameClick(it.id) }) {
                                GameCard(it)
                            }
                        }
                        item {
                            if (state.isLoadingNextPage) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp)
                                ) {
                                    CircularProgressIndicator()
                                }
                            }
                        }
                    }

                    val shouldLoadMore by remember {
                        derivedStateOf {
                            val lastVisibleItem = listState.layoutInfo.visibleItemsInfo.lastOrNull()
                            lastVisibleItem != null && lastVisibleItem.index == listState.layoutInfo.totalItemsCount - 1 && !state.isLoadingNextPage && !state.endReached
                        }
                    }

                    LaunchedEffect(shouldLoadMore) {
                        if (shouldLoadMore) {
                            onEvent(HomeIntent.LoadNext)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun HomeScreenLoading() {
    val shimmerColors = listOf(
        GIOTheme.color.accent.copy(alpha = 0.6f),
        GIOTheme.color.accent.copy(alpha = 0.2f),
        GIOTheme.color.accent.copy(alpha = 0.6f),
    )

    val transition = rememberInfiniteTransition(label = "shimmer")
    val translateAnim = transition.animateFloat(
        initialValue = 0f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ), label = "shimmer_anim"
    )

    val brush = Brush.linearGradient(
        colors = shimmerColors,
        start = Offset.Zero,
        end = Offset(x = translateAnim.value, y = translateAnim.value)
    )

    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier
            .fillMaxSize()
            .background(color = GIOTheme.color.primary)
            .padding(WindowInsets.statusBars.asPaddingValues())
    ) {
        // Title Placeholder
        Spacer(modifier = Modifier.height(8.dp))
        Box(
            modifier = Modifier
                .height(32.dp)
                .fillMaxWidth(0.5f)
                .padding(horizontal = 16.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(brush)
        )

        // Search Field Placeholder
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .padding(horizontal = 16.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(brush)
        )

        LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            // Genres Placeholder
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(5) {
                        Box(
                            modifier = Modifier
                                .width(80.dp)
                                .height(36.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(brush)
                        )
                    }
                }
            }

            // Game Cards Placeholder
            items(3) {
                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(brush)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(0.7f)
                            .height(24.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(brush)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(0.9f)
                            .height(40.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(brush)
                    )
                }
            }
        }
    }
}
