package shemees.dev.gameio.di

import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module
import shemees.dev.gameio.domain.usecase.GetGamesListUseCase

val useCaseModule = module {
    singleOf(::GetGamesListUseCase)
}