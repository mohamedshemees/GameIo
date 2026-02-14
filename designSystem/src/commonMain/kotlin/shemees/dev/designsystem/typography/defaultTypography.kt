
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import gameio.designsystem.generated.resources.Res
import gameio.designsystem.generated.resources.space_grotesk_bold
import gameio.designsystem.generated.resources.space_grotesk_light
import gameio.designsystem.generated.resources.space_grotesk_medium
import gameio.designsystem.generated.resources.space_grotesk_regular
import gameio.designsystem.generated.resources.space_grotesk_semibold
import org.jetbrains.compose.resources.Font
import shemees.dev.designsystem.typography.Typography

@Composable
fun provideTypography() : Typography {
     val spaceGroteskFontFamily = FontFamily(
        Font(Res.font.space_grotesk_medium, weight = FontWeight.Medium),
        Font(Res.font.space_grotesk_regular, weight = FontWeight.Normal),
        Font(Res.font.space_grotesk_semibold, weight = FontWeight.SemiBold),
        Font(Res.font.space_grotesk_bold, weight = FontWeight.Bold),
        Font(Res.font.space_grotesk_light, weight = FontWeight.Light),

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
    return defaultTypography
}