package ru.alexeypostnov.cookflow.core.domain.usecase

import ru.alexeypostnov.cookflow.core.domain.repository.RecipesRepository

interface PostFavouriteUseCase {
    suspend operator fun invoke(recipeId: Int): Result<Unit>
}

class PostFavouriteUseCaseImpl(
    private val repository: RecipesRepository
): PostFavouriteUseCase {
    override suspend fun invoke(recipeId: Int): Result<Unit> =
        repository.postFavouriteRecipe(recipeId)
}