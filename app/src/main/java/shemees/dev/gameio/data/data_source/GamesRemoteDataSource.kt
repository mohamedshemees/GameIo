package shemees.dev.gameio.data.data_source

import shemees.dev.gameio.data.dto.GameDetailsDto
import shemees.dev.gameio.data.dto.GameDto

interface GamesRemoteDataSource {
    suspend fun getGames(page: Int, pageSize: Int): List<GameDto>
    suspend fun getGameDetails(gameId: String): GameDetailsDto
}