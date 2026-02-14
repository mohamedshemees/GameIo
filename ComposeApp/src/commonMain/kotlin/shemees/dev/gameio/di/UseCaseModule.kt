package shemees.dev.gameio.di

import org.koin.dsl.module
import shemees.dev.gameio.presentation.domain.usecase.GetGameDetailsUseCase
import shemees.dev.gameio.presentation.domain.usecase.GetGamesListUseCase
import shemees.dev.gameio.presentation.domain.usecase.GetGenresUseCase

val useCaseModule = module {
    single { GetGamesListUseCase(get()) }
    single { GetGenresUseCase(get()) }
    single { GetGameDetailsUseCase(get()) }
}
