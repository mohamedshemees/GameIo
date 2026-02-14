package shemees.dev.gameio.presentation.feature.home.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import shemees.dev.designsystem.GIOTheme


@Composable
fun SearchField(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    TextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = modifier.fillMaxWidth(),
        placeholder = { Text(text = "Search for games", style = GIOTheme.typography.body.copy(color = GIOTheme.color.secondaryTextColor)) },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                tint = GIOTheme.color.secondaryTextColor,
                contentDescription = "Search Icon"
            )
        },
        shape = RoundedCornerShape(16.dp),
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            focusedContainerColor = GIOTheme.color.accent,
            unfocusedContainerColor = GIOTheme.color.accent,
            cursorColor = GIOTheme.color.textColor
        ),
        singleLine = true,
        textStyle = GIOTheme.typography.body.copy(color = GIOTheme.color.textColor),
    )
}
