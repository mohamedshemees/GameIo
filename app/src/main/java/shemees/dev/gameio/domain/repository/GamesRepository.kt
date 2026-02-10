package shemees.dev.gameio.domain.repository

import shemees.dev.gameio.domain.entity.Game
import shemees.dev.gameio.domain.entity.GameDetails

interface GamesRepository {
    suspend fun getGames(page: Int, pageSize: Int): List<Game>
    suspend fun getGameDetails(gameId: String): GameDetails
}
