package shemees.dev.gameio.di

import org.koin.dsl.module
import shemees.dev.gameio.data.data_source.GameRemoteDataSourceImpl
import shemees.dev.gameio.data.data_source.GamesRemoteDataSource

val dataSourceModule = module {
    single<GamesRemoteDataSource> { GameRemoteDataSourceImpl(get()) }
}
