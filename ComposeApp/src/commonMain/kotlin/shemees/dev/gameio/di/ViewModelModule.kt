package shemees.dev.gameio.di

import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import shemees.dev.gameio.presentation.feature.game_details.GameDetailsViewModel
import shemees.dev.gameio.presentation.feature.home.HomeViewModel

val viewModelModule = module {
    viewModelOf(::HomeViewModel)
    viewModelOf(::GameDetailsViewModel)
}
