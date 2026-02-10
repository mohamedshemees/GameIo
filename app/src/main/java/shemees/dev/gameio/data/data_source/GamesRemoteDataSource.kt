package shemees.dev.gameio.data.data_source

import shemees.dev.gameio.data.dto.GameDetailsDto
import shemees.dev.gameio.data.dto.GameDto
import shemees.dev.gameio.data.dto.GenreDto

interface GamesRemoteDataSource {
    suspend fun getGames(page: Int, pageSize: Int, genres: String? = null): List<GameDto>
    suspend fun getGenres(): List<GenreDto>
    suspend fun getGameDetails(gameId: String): GameDetailsDto
}
