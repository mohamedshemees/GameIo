package shemees.dev.gameio.presentation.di

import org.koin.dsl.module
import shemees.dev.gameio.data.data_source.GameRemoteDataSourceImpl
import shemees.dev.gameio.data.data_source.GamesRemoteDataSource
//import shemees.dev.gameio.data.local.GamesLocalDataSource
//import shemees.dev.gameio.data.local.GamesLocalDataSourceImpl

val dataSourceModule = module {
    single<GamesRemoteDataSource> { GameRemoteDataSourceImpl(get()) }
//    single<GamesLocalDataSource> { GamesLocalDataSourceImpl(get(), get()) }
}
