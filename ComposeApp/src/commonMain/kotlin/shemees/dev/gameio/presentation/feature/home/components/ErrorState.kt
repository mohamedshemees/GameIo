package shemees.dev.gameio.presentation.presentation.feature.home.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import gameio.composeapp.generated.resources.img_error
import org.jetbrains.compose.resources.painterResource
import shemees.dev.designsystem.GIOTheme


@Composable
fun ErrorState(onRetry: () -> Unit) {
    Column(
        modifier = Modifier
            .background(color = GIOTheme.color.primary)
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource( Res.drawable.img_error),
            contentDescription = "Connection Error"
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Connection Error",
            style = GIOTheme.typography.subHeading.copy(color = GIOTheme.color.textColor)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "We're having trouble connecting to the server. Please check your internet connection and try again.",
            style = GIOTheme.typography.body.copy(color = GIOTheme.color.secondaryTextColor),
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onRetry) {
            Text(text = "Retry")
        }
    }
}
