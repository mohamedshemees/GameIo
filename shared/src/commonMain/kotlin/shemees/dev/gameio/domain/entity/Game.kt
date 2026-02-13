package shemees.dev.gameio.domain.entity

data class Game(
    val id: Int,
    val name: String,
    val image: String,
    val description: String,
    val rating : Double,
    val reviewsCount: Int
)