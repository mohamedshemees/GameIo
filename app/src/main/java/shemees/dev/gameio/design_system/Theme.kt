package shemees.dev.gameio.design_system

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import shemees.dev.gameio.design_system.color.ColorScheme
import shemees.dev.gameio.design_system.color.LocalColorScheme

object Theme{
    val color: ColorScheme
        @Composable @ReadOnlyComposable get() = LocalColorScheme.current
}