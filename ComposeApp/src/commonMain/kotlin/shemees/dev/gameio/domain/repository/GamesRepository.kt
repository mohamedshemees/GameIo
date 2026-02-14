package shemees.dev.gameio.domain.repository

import shemees.dev.gameio.presentation.domain.entity.Game
import shemees.dev.gameio.presentation.domain.entity.GameDetails
import shemees.dev.gameio.presentation.domain.entity.Genre


interface GamesRepository {
    suspend fun getGames(page: Int, pageSize: Int, genres: String? = null): List<Game>
    suspend fun getGenres(): List<Genre>
    suspend fun getGameDetails(gameId: Int): GameDetails
}
