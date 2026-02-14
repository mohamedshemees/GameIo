package shemees.dev.gameio.presentation.domain.usecase

import shemees.dev.gameio.domain.repository.GamesRepository

class GetGameDetailsUseCase(private val gamesRepository: GamesRepository) {
    suspend operator fun invoke(gameId: Int) = gamesRepository.getGameDetails(gameId)
}
