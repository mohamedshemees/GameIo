package shemees.dev.gameio.presentation.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ScreenshotDto(
    @SerialName("image")
    val image: String?
)

@Serializable
data class ScreenshotsResponse(
    @SerialName("results")
    val results: List<ScreenshotDto>
)
