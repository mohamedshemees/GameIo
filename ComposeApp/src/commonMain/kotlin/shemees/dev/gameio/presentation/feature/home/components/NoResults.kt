package shemees.dev.gameio.presentation.presentation.feature.home.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import gameio.composeapp.generated.resources.Res
import gameio.composeapp.generated.resources.img_no_result
import org.jetbrains.compose.resources.painterResource
import shemees.dev.designsystem.GIOTheme


@Composable
fun NoResults(onClearFilters: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource( Res.drawable.img_no_result),
            contentDescription = "No search results"
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "We couldn't find any games that match your search criteria. Please try adjusting your filters or search terms.",
            style = GIOTheme.typography.body.copy(color = GIOTheme.color.textColor),
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onClearFilters) {
            Text(text = "Clear Filters")
        }
    }
}
