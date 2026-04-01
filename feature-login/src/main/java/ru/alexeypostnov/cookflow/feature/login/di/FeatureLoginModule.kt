package ru.alexeypostnov.cookflow.feature.login.di

import org.koin.dsl.module

private val featureLoginViewModelModule = module {  }

val featureLoginModule = module {
    includes(
        featureLoginViewModelModule
    )
}