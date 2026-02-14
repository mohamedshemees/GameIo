package shemees.dev.designsystem.typography

import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.TextStyle

@Immutable
data class Typography(
    val heading : TextStyle,
    val subHeading : TextStyle,
    val body : TextStyle,
    val caption : TextStyle,
)
