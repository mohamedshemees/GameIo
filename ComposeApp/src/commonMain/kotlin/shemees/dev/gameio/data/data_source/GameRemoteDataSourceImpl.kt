package shemees.dev.gameio.data.data_source

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import shemees.dev.gameio.presentation.data.dto.GameDetailsDto
import shemees.dev.gameio.presentation.data.dto.GameDto
import shemees.dev.gameio.presentation.data.dto.GamesResponse
import shemees.dev.gameio.presentation.data.dto.GenreDto
import shemees.dev.gameio.presentation.data.dto.GenresResponse
import shemees.dev.gameio.presentation.data.dto.MovieDto
import shemees.dev.gameio.presentation.data.dto.MoviesResponse
import shemees.dev.gameio.presentation.data.dto.ScreenshotDto
import shemees.dev.gameio.presentation.data.dto.ScreenshotsResponse


class GameRemoteDataSourceImpl(
    private val httpClient: HttpClient
) : GamesRemoteDataSource {
    override suspend fun getGames(page: Int, pageSize: Int, genres: String?): List<GameDto> {
        return httpClient.get("games") {
            parameter("page", page)
            parameter("page_size", pageSize)
            genres?.let { parameter("genres", it) }
        }.body<GamesResponse>().games
    }

    override suspend fun getGenres(): List<GenreDto> {
        return httpClient.get("genres").body<GenresResponse>().genres
    }

    override suspend fun getGameDetails(gameId: Int): GameDetailsDto {
        return httpClient.get("games/$gameId").body()
    }

    override suspend fun getGameScreenshots(gameId: Int): List<ScreenshotDto> {
        return httpClient.get("games/$gameId/screenshots").body<ScreenshotsResponse>().results
    }

    override suspend fun getGameMovies(gameId: Int): List<MovieDto> {
        return httpClient.get("games/$gameId/movies").body<MoviesResponse>().results
    }
}
