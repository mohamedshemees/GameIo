package shemees.dev.gameio.design_system

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import shemees.dev.gameio.design_system.color.ColorScheme
import shemees.dev.gameio.design_system.color.LocalColorScheme
import shemees.dev.gameio.design_system.typography.LocalTypography
import shemees.dev.gameio.design_system.typography.Typography

object Theme{
    val color: ColorScheme
        @Composable @ReadOnlyComposable get() = LocalColorScheme.current
    val typography : Typography
        @Composable @ReadOnlyComposable get() = LocalTypography.current

}