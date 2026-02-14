package shemees.dev.gameio.presentation.di

import org.koin.dsl.module
import shemees.dev.gameio.data.repository.GamesRepositoryImpl
import shemees.dev.gameio.domain.repository.GamesRepository

val repositoryModule = module {
    single<GamesRepository> { GamesRepositoryImpl(get()) }
}
