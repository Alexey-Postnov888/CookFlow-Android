package ru.alexeypostnov.cookflow.feature.recipe.di

import org.koin.dsl.module

private val featureRecipeViewModelModule = module {  }

val featureRecipeModule = module {
    includes(
        featureRecipeViewModelModule
    )
}