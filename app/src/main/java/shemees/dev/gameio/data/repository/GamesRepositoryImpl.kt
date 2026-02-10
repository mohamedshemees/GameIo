package shemees.dev.gameio.data.repository

import shemees.dev.gameio.data.data_source.GamesRemoteDataSource
import shemees.dev.gameio.data.mapper.toDomain
import shemees.dev.gameio.domain.entity.Game
import shemees.dev.gameio.domain.entity.GameDetails
import shemees.dev.gameio.domain.repository.GamesRepository

class GamesRepositoryImpl(
private val remoteDataSource: GamesRemoteDataSource
) : GamesRepository {
    override suspend fun getGames(page: Int, pageSize: Int): List<Game> {
       return remoteDataSource.getGames(page,pageSize).map { it.toDomain() }
    }

    override suspend fun getGameDetails(gameId: String): GameDetails {
        TODO("Not yet implemented")
    }
}