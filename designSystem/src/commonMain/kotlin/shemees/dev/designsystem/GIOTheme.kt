package shemees.dev.designsystem

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import shemees.dev.gameio.presentation.design_system.color.ColorScheme
import shemees.dev.gameio.presentation.design_system.color.LocalColorScheme
import shemees.dev.designsystem.typography.LocalTypography
import shemees.dev.designsystem.typography.Typography

object GIOTheme{
    val color: ColorScheme
        @Composable @ReadOnlyComposable get() = LocalColorScheme.current
    val typography : Typography
        @Composable @ReadOnlyComposable get() = LocalTypography.current

}