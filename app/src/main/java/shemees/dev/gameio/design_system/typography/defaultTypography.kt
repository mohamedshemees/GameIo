package shemees.dev.gameio.design_system.typography

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import shemees.dev.gameio.R

private val spaceGroteskFontFamily= FontFamily(
    Font(R.font.space_grotesk_medium,weight = FontWeight.Medium),
    Font(R.font.space_grotesk_regular,weight = FontWeight.Normal),
    Font(R.font.space_grotesk_semibold,weight = FontWeight.SemiBold),
    Font(R.font.space_grotesk_bold,weight = FontWeight.Bold),
    Font(R.font.space_grotesk_light,weight = FontWeight.Light),

)
val defaultTypography = Typography(
    heading = TextStyle(
        fontFamily = spaceGroteskFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 32.sp,
    ),
    subHeading = TextStyle(
        fontFamily = spaceGroteskFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp,
    ),
    body = TextStyle(
        fontFamily = spaceGroteskFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
    ),
    caption = TextStyle(
        fontFamily = spaceGroteskFontFamily,
        fontWeight = FontWeight.Light,
        fontSize = 14.sp,
    )
)