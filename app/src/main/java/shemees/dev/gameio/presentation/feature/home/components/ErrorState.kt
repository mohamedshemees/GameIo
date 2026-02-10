package shemees.dev.gameio.presentation.feature.home.components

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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import shemees.dev.gameio.R
import shemees.dev.gameio.design_system.Theme

@Composable
fun ErrorState(onRetry: () -> Unit) {
    Column(
        modifier = Modifier
            .background(color = Theme.color.primary)
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_error),
            contentDescription = "Connection Error"
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Connection Error",
            style = Theme.typography.subHeading.copy(color = Theme.color.textColor)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "We're having trouble connecting to the server. Please check your internet connection and try again.",
            style = Theme.typography.body.copy(color = Theme.color.secondaryTextColor),
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onRetry) {
            Text(text = "Retry")
        }
    }
}
