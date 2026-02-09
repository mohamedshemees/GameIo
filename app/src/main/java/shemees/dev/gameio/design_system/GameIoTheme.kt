package shemees.dev.gameio.design_system

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import shemees.dev.gameio.design_system.color.DefaultDarkColorScheme
import shemees.dev.gameio.design_system.color.DefaultLightColorScheme
import shemees.dev.gameio.design_system.color.LocalColorScheme

@Composable
fun GameIOTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DefaultDarkColorScheme
        else -> DefaultLightColorScheme
    }
    CompositionLocalProvider(
        LocalColorScheme provides colorScheme
    ) {
        content()
    }
}
