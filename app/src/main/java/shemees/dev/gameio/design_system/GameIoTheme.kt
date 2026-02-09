package shemees.dev.gameio.design_system

import androidx.activity.compose.LocalActivityResultRegistryOwner.provides
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import shemees.dev.gameio.design_system.color.DefaultDarkColorScheme
import shemees.dev.gameio.design_system.color.DefaultLightColorScheme
import shemees.dev.gameio.design_system.color.LocalColorScheme
import shemees.dev.gameio.design_system.typography.LocalTypography
import shemees.dev.gameio.design_system.typography.defaultTypography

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
        LocalColorScheme provides colorScheme,
        LocalTypography provides defaultTypography
    ) {
        content()
    }
}
