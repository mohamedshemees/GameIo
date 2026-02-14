package shemees.dev.gameio.di

import org.koin.dsl.module
import shemees.dev.gameio.presentation.di.dataSourceModule
import shemees.dev.gameio.presentation.di.repositoryModule

val appModule = module {
    includes(
        networkModule,
        //databaseModule,
        dataSourceModule,
        repositoryModule,
        useCaseModule,
        viewModelModule
    )
}
