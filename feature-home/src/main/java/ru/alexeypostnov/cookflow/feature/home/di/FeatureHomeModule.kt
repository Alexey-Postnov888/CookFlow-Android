package ru.alexeypostnov.cookflow.feature.home.di

import org.koin.dsl.module

private val featureNomeViewModelModule = module {  }

val featureHomeModule = module {
    includes(
        featureNomeViewModelModule
    )
}