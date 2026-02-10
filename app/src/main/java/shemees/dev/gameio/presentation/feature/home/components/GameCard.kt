package shemees.dev.gameio.presentation.feature.home.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import shemees.dev.gameio.design_system.Theme
import shemees.dev.gameio.presentation.feature.home.GameUiState

@Composable
fun GameCard(game: GameUiState) {
    Box(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(Theme.color.accent)
            .fillMaxWidth()
            .padding(8.dp)

    ) {
        Column {
            AsyncImage(
                model = game.image,
                contentDescription = game.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
            )
            Text(text = game.name, style = Theme.typography.subHeading.copy(color = Theme.color.secondaryTextColor))
            Spacer(modifier = Modifier.height(8.dp))
            Row {
                Text(text = game.rating, style = Theme.typography.caption.copy(color = Theme.color.secondaryTextColor))
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "•", style = Theme.typography.caption.copy(color = Theme.color.secondaryTextColor))
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = game.reviews, style = Theme.typography.caption.copy(color = Theme.color.secondaryTextColor))
            }
        }
    }
}
