package shemees.dev.gameio.presentation.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MovieDto(
    @SerialName("preview")
    val preview: String?,
    @SerialName("data")
    val data: MovieDataDto?
)

@Serializable
data class MovieDataDto(
    @SerialName("480")
    val movie: String?
)

@Serializable
data class MoviesResponse(
    @SerialName("results")
    val results: List<MovieDto>
)
