package ru.alexeypostnov.cookflow.feature.favourites.di

import org.koin.dsl.module

private val featureFavouritesViewModelModule = module {  }

val featureFavouritesModule = module {
    includes(
        featureFavouritesViewModelModule
    )
}