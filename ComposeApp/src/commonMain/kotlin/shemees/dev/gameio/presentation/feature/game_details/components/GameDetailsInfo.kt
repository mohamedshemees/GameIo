package shemees.dev.gameio.presentation.presentation.feature.game_details.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import shemees.dev.designsystem.GIOTheme
import shemees.dev.gameio.presentation.presentation.feature.game_details.GameDetailsUiState


@Composable
fun GameDetailsInfo(state: GameDetailsUiState) {
    Column(modifier = Modifier.padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = state.rating, style = GIOTheme.typography.heading.copy(fontSize = 24.sp, color = GIOTheme.color.secondaryTextColor))
            Spacer(modifier = Modifier.padding(4.dp))
            Icon(Icons.Default.Star, contentDescription = "Rating", tint = GIOTheme.color.secondaryTextColor)
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = state.description,
            maxLines = 15,
            overflow = TextOverflow.Ellipsis,
            style = GIOTheme.typography.body.copy(color = GIOTheme.color.secondaryTextColor)
        )
    }
}
