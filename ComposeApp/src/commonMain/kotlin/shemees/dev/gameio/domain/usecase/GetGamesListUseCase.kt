package shemees.dev.gameio.presentation.domain.usecase

import shemees.dev.gameio.domain.repository.GamesRepository


class GetGamesListUseCase(private val gamesRepository: GamesRepository) {
    suspend operator fun invoke(page: Int, pageSize: Int, genres: String? = null) =
        gamesRepository.getGames(page, pageSize, genres)
}
