package shemees.dev.gameio.domain.entity

data class GameDetails(
    val name: String,
    val description: String,
    val released: String,
    val rating: Double,
    val screenshots: List<String>,
    val movies: List<String>
)
