package shemees.dev.designsystem

import provideTypography
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import shemees.dev.designsystem.typography.LocalTypography
import shemees.dev.gameio.presentation.design_system.color.DefaultDarkColorScheme
import shemees.dev.gameio.presentation.design_system.color.DefaultLightColorScheme
import shemees.dev.gameio.presentation.design_system.color.LocalColorScheme

@Composable
fun GameIOTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val navColor = LocalColorScheme.current.primary
    val colorScheme = when {
        darkTheme -> DefaultDarkColorScheme
        else -> DefaultLightColorScheme
    }
    val defaultTypography = provideTypography()
    CompositionLocalProvider(
        LocalColorScheme provides colorScheme,
        LocalTypography provides defaultTypography
    ) {
        content()
    }
}
