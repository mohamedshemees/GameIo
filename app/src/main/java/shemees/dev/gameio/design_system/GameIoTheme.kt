package shemees.dev.gameio.design_system

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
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
    val navColor = LocalColorScheme.current.primary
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
    val view = LocalView.current
    val window = (view.context as Activity).window
    SideEffect {
        WindowCompat.getInsetsController(window, view)
            .isAppearanceLightStatusBars = false
        window.navigationBarColor = navColor.toArgb()
    }
}
