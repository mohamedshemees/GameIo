package shemees.dev.gameio.presentation.feature.home.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import shemees.dev.designsystem.GIOTheme
import shemees.dev.gameio.presentation.presentation.feature.home.GenreUiState


@Composable
fun GenreChip(genre: GenreUiState, onGenreSelected: (GenreUiState) -> Unit) {
    val backgroundColor by animateColorAsState(
        targetValue = if (genre.isSelected) GIOTheme.color.secondaryTextColor
        else GIOTheme.color.accent,
        label = "GenreChip Background Color"
    )
    val textColor = GIOTheme.color.textColor

    Box(
        modifier = Modifier
            .clip(shape = RoundedCornerShape(8.dp))
            .background(color = backgroundColor, shape = RoundedCornerShape(8.dp))
            .clickable { onGenreSelected(genre) }
    ) {
        Text(
            text = genre.name,
            style = GIOTheme.typography.caption.copy(color = textColor),
            modifier = Modifier.padding(8.dp)
        )
    }
}
