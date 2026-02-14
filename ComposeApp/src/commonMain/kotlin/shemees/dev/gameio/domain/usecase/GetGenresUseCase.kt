package shemees.dev.gameio.presentation.domain.usecase

import shemees.dev.gameio.domain.repository.GamesRepository


class GetGenresUseCase(private val gamesRepository: GamesRepository) {
    suspend operator fun invoke() = gamesRepository.getGenres()
}
