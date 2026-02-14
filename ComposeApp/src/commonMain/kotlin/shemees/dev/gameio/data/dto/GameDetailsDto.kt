package shemees.dev.gameio.presentation.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GameDetailsDto(
    @SerialName("name")
    val name: String?,
    @SerialName("description_raw")
    val description: String?,
    @SerialName("released")
    val released: String?,
    @SerialName("rating")
    val rating: Double?
)
