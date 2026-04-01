package ru.alexeypostnov.cookflow.feature.account.di

import org.koin.dsl.module

private val featureAccountViewModelModule = module {  }

val featureAccountModule = module {
    includes(
        featureAccountViewModelModule
    )
}