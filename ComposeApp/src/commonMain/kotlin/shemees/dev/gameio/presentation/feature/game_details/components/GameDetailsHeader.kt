package shemees.dev.gameio.presentation.feature.game_details.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import shemees.dev.designsystem.GIOTheme
import shemees.dev.gameio.presentation.presentation.feature.game_details.GameDetailsUiState


@Composable
fun GameDetailsHeader(state: GameDetailsUiState) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp),
        contentAlignment = Alignment.BottomStart
    ) {
        AsyncImage(
            model = state.screenshots.firstOrNull(),
            contentDescription = state.name,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, GIOTheme.color.primary),
                        startY = 300f
                    )
                )
        )
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = state.name, style = GIOTheme.typography.heading.copy(fontSize = 32.sp, color = Color.White))
            Text(text = "Release Date: ${state.released}", style = GIOTheme.typography.caption.copy(color = Color.White.copy(alpha = 0.8f)))
        }
    }
}
