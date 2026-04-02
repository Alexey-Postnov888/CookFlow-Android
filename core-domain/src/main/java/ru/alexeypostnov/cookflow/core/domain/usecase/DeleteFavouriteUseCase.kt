package ru.alexeypostnov.cookflow.core.domain.usecase

import ru.alexeypostnov.cookflow.core.domain.repository.RecipesRepository

interface DeleteFavouriteUseCase {
    suspend operator fun invoke(recipeId: Int): Result<Unit>
}

class DeleteFavouriteUseCaseImpl(
    private val repository: RecipesRepository
): DeleteFavouriteUseCase {
    override suspend fun invoke(recipeId: Int): Result<Unit> =
        repository.deleteFavouriteRecipe(recipeId)
}