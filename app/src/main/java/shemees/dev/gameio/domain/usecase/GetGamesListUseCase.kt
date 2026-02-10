package shemees.dev.gameio.domain.usecase

import shemees.dev.gameio.domain.entity.Game
import shemees.dev.gameio.domain.repository.GamesRepository

class GetGamesListUseCase(
    private val gamesRepository: GamesRepository
) {
    suspend operator fun invoke(page: Int, pageSize: Int) : List<Game> {
       return gamesRepository.getGames(page , pageSize)
    }
}