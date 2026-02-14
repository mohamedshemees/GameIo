package shemees.dev.gameio.data.data_source

import shemees.dev.gameio.presentation.data.dto.GameDetailsDto
import shemees.dev.gameio.presentation.data.dto.GameDto
import shemees.dev.gameio.presentation.data.dto.GenreDto
import shemees.dev.gameio.presentation.data.dto.MovieDto
import shemees.dev.gameio.presentation.data.dto.ScreenshotDto


interface GamesRemoteDataSource {
    suspend fun getGames(page: Int, pageSize: Int, genres: String? = null): List<GameDto>
    suspend fun getGenres(): List<GenreDto>
    suspend fun getGameDetails(gameId: Int): GameDetailsDto
    suspend fun getGameScreenshots(gameId: Int): List<ScreenshotDto>
    suspend fun getGameMovies(gameId: Int): List<MovieDto>
}
