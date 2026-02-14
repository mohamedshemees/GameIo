package shemees.dev.gameio.presentation.presentation.feature.home.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import shemees.dev.gameio.presentation.feature.home.components.GenreChip
import shemees.dev.gameio.presentation.presentation.feature.home.GenreUiState

@Composable
fun GenresRow(genres: List<GenreUiState>, onGenreSelected: (GenreUiState) -> Unit) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        items(genres, key = { it.id }) {
            GenreChip(it, onGenreSelected)
        }
    }
}
