package shemees.dev.gameio.domain.usecase

import shemees.dev.gameio.domain.repository.GamesRepository


class GetGenresUseCase(private val gamesRepository: GamesRepository) {
    suspend operator fun invoke() = gamesRepository.getGenres()
}
