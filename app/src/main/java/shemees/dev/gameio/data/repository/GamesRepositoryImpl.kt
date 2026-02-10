package shemees.dev.gameio.data.repository

import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import shemees.dev.gameio.data.data_source.GamesRemoteDataSource
import shemees.dev.gameio.data.local.GamesLocalDataSource
import shemees.dev.gameio.data.mappers.toGameDetails
import shemees.dev.gameio.data.mappers.toDomain
import shemees.dev.gameio.data.mappers.toEntity
import shemees.dev.gameio.data.mappers.toGenre
import shemees.dev.gameio.data.mappers.toGenreEntity
import shemees.dev.gameio.domain.entity.Game
import shemees.dev.gameio.domain.entity.GameDetails
import shemees.dev.gameio.domain.entity.Genre
import shemees.dev.gameio.domain.repository.GamesRepository

class GamesRepositoryImpl(
    private val remoteDataSource: GamesRemoteDataSource,
    private val localDataSource: GamesLocalDataSource
) : GamesRepository {

    override suspend fun getGames(page: Int, pageSize: Int, genres: String?): List<Game> {
        return try {
            val remoteGames = remoteDataSource.getGames(page, pageSize, genres)
            if (page == 1) {
                localDataSource.clearGames()
            }
            localDataSource.insertGames(remoteGames.map { it.toEntity() })
            remoteGames.map { it.toDomain() }
        } catch (e: Exception) {
            val offset = (page - 1) * pageSize
            val cachedGames = localDataSource.getGames(pageSize, offset).map { it.toDomain() }
            if (page == 1 && cachedGames.isEmpty()) {
                throw Exception("No Games found")
            } else {
                cachedGames
            }
        }
    }

    override suspend fun getGenres(): List<Genre> {
        return try {
            val remoteGenres = remoteDataSource.getGenres()
            localDataSource.clearGenres()
            localDataSource.insertGenres(remoteGenres.map { it.toGenreEntity() })
            remoteGenres.map { it.toGenre() }
        } catch (e: Exception) {
            val cachedGenres = localDataSource.getGenres().map { it.toGenre() }
            cachedGenres.ifEmpty {
                throw Exception("No genres found")
            }
        }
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
