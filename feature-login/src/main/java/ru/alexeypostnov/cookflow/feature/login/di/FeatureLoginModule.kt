package ru.alexeypostnov.cookflow.feature.login.di

import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.bind
import org.koin.dsl.module
import ru.alexeypostnov.cookflow.core.domain.usecase.LoginUseCase
import ru.alexeypostnov.cookflow.core.domain.usecase.LoginUseCaseImpl
import ru.alexeypostnov.cookflow.feature.login.presentation.LoginViewModel

private val featureLoginViewModelModule = module {
    viewModel { LoginViewModel(get(), get()) }
}

private val featureLoginUseCaseModule = module {
    singleOf(::LoginUseCaseImpl) bind LoginUseCase::class
}

val featureLoginModule = module {
    includes(
        featureLoginViewModelModule,
        featureLoginUseCaseModule
    )
}