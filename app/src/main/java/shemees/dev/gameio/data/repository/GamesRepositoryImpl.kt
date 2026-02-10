package shemees.dev.gameio.data.repository

import shemees.dev.gameio.data.data_source.GamesRemoteDataSource
import shemees.dev.gameio.data.mappers.toDomain
import shemees.dev.gameio.data.mappers.toGenre
import shemees.dev.gameio.domain.entity.Game
import shemees.dev.gameio.domain.entity.GameDetails
import shemees.dev.gameio.domain.entity.Genre
import shemees.dev.gameio.domain.repository.GamesRepository

class GamesRepositoryImpl(
    private val gamesRemoteDataSource: GamesRemoteDataSource
) : GamesRepository {
    override suspend fun getGames(page: Int, pageSize: Int, genres: String?): List<Game> {
        return gamesRemoteDataSource.getGames(page, pageSize, genres).map { it.toDomain() }
    }

    override suspend fun getGenres(): List<Genre> {
        return gamesRemoteDataSource.getGenres().map { it.toGenre() }
    }

    override suspend fun getGameDetails(gameId: Int): GameDetails {
        TODO("Not yet implemented")
    }
}
