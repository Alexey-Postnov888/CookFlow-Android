package ru.alexeypostnov.cookflow.feature.home.di

import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.bind
import org.koin.dsl.module
import ru.alexeypostnov.cookflow.core.domain.usecase.GetAllRecipesUseCase
import ru.alexeypostnov.cookflow.core.domain.usecase.GetAllRecipesUseCaseImpl
import ru.alexeypostnov.cookflow.feature.home.presentation.HomeViewModel

private val featureHomeViewModelModule = module {
    viewModel { HomeViewModel(get()) }
}

private val featureHomeUseCasesModule = module {
    singleOf(::GetAllRecipesUseCaseImpl) bind GetAllRecipesUseCase::class
}

val featureHomeModule = module {
    includes(
        featureHomeViewModelModule,
        featureHomeUseCasesModule
    )
}