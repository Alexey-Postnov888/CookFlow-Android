package ru.alexeypostnov.cookflow.feature.recipe.di

import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.bind
import org.koin.dsl.module
import ru.alexeypostnov.cookflow.core.domain.usecase.GetRecipeByIdUseCase
import ru.alexeypostnov.cookflow.core.domain.usecase.GetRecipeByIdUseCaseImpl
import ru.alexeypostnov.cookflow.feature.recipe.presentation.RecipeViewModel

private val featureRecipeViewModelModule = module {
    viewModel { (recipeId: Int) ->
        RecipeViewModel(recipeId, get())
    }
}

private val featureRecipeUseCasesModule = module {
    singleOf(::GetRecipeByIdUseCaseImpl) bind GetRecipeByIdUseCase::class
}

val featureRecipeModule = module {
    includes(
        featureRecipeViewModelModule,
        featureRecipeUseCasesModule
    )
}