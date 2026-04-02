package ru.alexeypostnov.cookflow.feature.favourites.di

import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.bind
import org.koin.dsl.module
import ru.alexeypostnov.cookflow.core.domain.usecase.GetFavouriteRecipesUseCase
import ru.alexeypostnov.cookflow.core.domain.usecase.GetFavouriteRecipesUseCaseImpl
import ru.alexeypostnov.cookflow.feature.favourites.presentation.FavouritesViewModel

private val featureFavouritesViewModelModule = module {
    viewModel { FavouritesViewModel (get())}
}

private val featureFavouritesUseCasesModule = module {
    singleOf(::GetFavouriteRecipesUseCaseImpl) bind GetFavouriteRecipesUseCase::class
}
val featureFavouritesModule = module {
    includes(
        featureFavouritesViewModelModule,
        featureFavouritesUseCasesModule
    )
}