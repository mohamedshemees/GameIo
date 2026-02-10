package shemees.dev.gameio.di

import org.koin.dsl.module

val appModule = module {
    includes(
        networkModule,
        databaseModule,
        dataSourceModule,
        repositoryModule,
        useCaseModule,
        viewModelModule
    )
}
