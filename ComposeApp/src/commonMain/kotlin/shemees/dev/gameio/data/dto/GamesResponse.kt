package shemees.dev.gameio.presentation.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GamesResponse(
    @SerialName("results")
    val games: List<GameDto>
)
