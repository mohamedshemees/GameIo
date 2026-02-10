package shemees.dev.gameio.data.data_source

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.url
import shemees.dev.gameio.data.dto.GameDetailsDto
import shemees.dev.gameio.data.dto.GameDto
import shemees.dev.gameio.data.dto.GamesResponse

class GameRemoteDataSourceImpl(
    private val httpClient: HttpClient
) : GamesRemoteDataSource {
    override suspend fun getGames(page: Int, pageSize: Int): List<GameDto> {
        TODO("Not yet implemented")
    }

    override suspend fun getGameDetails(gameId: String): GameDetailsDto {
        TODO("Not yet implemented")
    }
}