package shemees.dev.gameio.domain.entity

import java.util.Date

data class GameDetails(
    val id: String,
    val image: String,
    val description: String,
    val rating : Double,
    val releaseDate: Date, // add kotlinx date later
    val trailer : String,
    val screenshots: List<String>,
)