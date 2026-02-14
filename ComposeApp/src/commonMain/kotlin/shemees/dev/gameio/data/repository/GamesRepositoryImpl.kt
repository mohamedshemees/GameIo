package shemees.dev.gameio.data.repository

import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import shemees.dev.gameio.data.data_source.GamesRemoteDataSource
//import shemees.dev.gameio.data.local.GamesLocalDataSource
import shemees.dev.gameio.data.mappers.toDomain
import shemees.dev.gameio.data.mappers.toGenre

import shemees.dev.gameio.domain.repository.GamesRepository
import shemees.dev.gameio.presentation.data.mappers.toGameDetails
import shemees.dev.gameio.presentation.domain.entity.Game
import shemees.dev.gameio.presentation.domain.entity.GameDetails
import shemees.dev.gameio.presentation.domain.entity.Genre

class GamesRepositoryImpl(
    private val remoteDataSource: GamesRemoteDataSource,
//    private val localDataSource: GamesLocalDataSource
) : GamesRepository {

    override suspend fun getGames(page: Int, pageSize: Int, genres: String?): List<Game> {
        return remoteDataSource.getGames(page, pageSize, genres).map { it.toDomain() }
    }

    override suspend fun getGenres(): List<Genre> {
        return remoteDataSource.getGenres().map { it.toGenre() }
    }

    override suspend fun getGameDetails(gameId: Int): GameDetails = coroutineScope {
        val gameDetailsDeferred = async { remoteDataSource.getGameDetails(gameId) }
        val screenshotsDeferred = async { remoteDataSource.getGameScreenshots(gameId) }
        val moviesDeferred = async { remoteDataSource.getGameMovies(gameId) }

        val gameDetails = gameDetailsDeferred.await()
        val screenshots = screenshotsDeferred.await()
        val movies = moviesDeferred.await()

        gameDetails.toGameDetails(screenshots, movies)
    }
}
