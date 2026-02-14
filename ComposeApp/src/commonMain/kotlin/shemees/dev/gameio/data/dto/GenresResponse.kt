package shemees.dev.gameio.presentation.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GenresResponse(
    @SerialName("results")
    val genres: List<GenreDto>
)
