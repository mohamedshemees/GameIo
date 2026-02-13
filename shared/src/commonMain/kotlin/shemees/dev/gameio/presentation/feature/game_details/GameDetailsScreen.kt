package shemees.dev.gameio.presentation.feature.game_details

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import org.koin.compose.viewmodel.koinViewModel
import shemees.dev.gameio.design_system.Theme
import shemees.dev.gameio.presentation.feature.game_details.components.GameDetailsHeader
import shemees.dev.gameio.presentation.feature.game_details.components.GameDetailsInfo
import shemees.dev.gameio.presentation.feature.game_details.components.ScreenshotsSection
import shemees.dev.gameio.presentation.feature.game_details.components.TrailerSection
import shemees.dev.gameio.presentation.feature.home.components.ErrorState

@Composable
fun GameDetailsScreen(viewModel: GameDetailsViewModel = koinViewModel(), onBackClicked: () -> Unit) {
    val uiState by viewModel.uiState.collectAsState()

    Column(modifier = Modifier.fillMaxSize().background(Theme.color.primary)) {
        IconButton(onClick = onBackClicked, modifier = Modifier.padding(8.dp)) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Theme.color.textColor)
        }

        when {
            uiState.isLoading -> GameDetailsScreenLoading()
            uiState.error != null -> ErrorState(onRetry = { viewModel.handleIntent(GameDetailsIntent.Retry) })
            else -> {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    item { GameDetailsHeader(uiState) }
                    item { GameDetailsInfo(uiState) }
                    item { TrailerSection(uiState) }
                    item { ScreenshotsSection(uiState) }
                }
            }
        }
    }
}

@Composable
private fun GameDetailsScreenLoading() {
    val shimmerColors = listOf(
        Theme.color.accent.copy(alpha = 0.6f),
        Theme.color.accent.copy(alpha = 0.2f),
        Theme.color.accent.copy(alpha = 0.6f),
    )

    val transition = rememberInfiniteTransition(label = "shimmer_details")
    val translateAnim = transition.animateFloat(
        initialValue = 0f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ), label = "shimmer_details_anim"
    )

    val brush = Brush.linearGradient(
        colors = shimmerColors,
        start = Offset.Zero,
        end = Offset(x = translateAnim.value, y = translateAnim.value)
    )

    LazyColumn(modifier = Modifier.fillMaxSize()) {
        // Header placeholder
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
                    .background(brush)
            )
        }

        // Info placeholder
        item {
            Column(modifier = Modifier.padding(16.dp)) {
                Spacer(modifier = Modifier.height(16.dp))
                // Rating placeholder
                Box(
                    modifier = Modifier
                        .height(32.dp)
                        .width(100.dp)
                        .background(brush, shape = RoundedCornerShape(8.dp))
                )
                Spacer(modifier = Modifier.height(16.dp))
                // Description placeholder
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(20.dp)
                        .background(brush, shape = RoundedCornerShape(4.dp))
                )
                Spacer(modifier = Modifier.height(8.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.8f)
                        .height(20.dp)
                        .background(brush, shape = RoundedCornerShape(4.dp))
                )
                Spacer(modifier = Modifier.height(8.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.5f)
                        .height(20.dp)
                        .background(brush, shape = RoundedCornerShape(4.dp))
                )
            }
        }

        // Trailers placeholder
        item {
            Column(modifier = Modifier.padding(vertical = 16.dp)) {
                // Section title placeholder
                Box(
                    modifier = Modifier
                        .height(28.dp)
                        .width(150.dp)
                        .padding(start = 16.dp)
                        .background(brush, shape = RoundedCornerShape(8.dp))
                )
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(2) {
                        Box(
                            modifier = Modifier
                                .width(240.dp)
                                .height(135.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(brush)
                        )
                    }
                }
            }
        }

        // Screenshots placeholder
        item {
            Column(modifier = Modifier.padding(vertical = 16.dp)) {
                // Section title placeholder
                Box(
                    modifier = Modifier
                        .height(28.dp)
                        .width(150.dp)
                        .padding(start = 16.dp)
                        .background(brush, shape = RoundedCornerShape(8.dp))
                )
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(3) {
                        Box(
                            modifier = Modifier
                                .width(240.dp)
                                .height(135.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(brush)
                        )
                    }
                }
            }
        }
    }
}
