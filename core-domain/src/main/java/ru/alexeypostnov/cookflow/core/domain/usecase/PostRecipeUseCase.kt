package ru.alexeypostnov.cookflow.core.domain.usecase

import ru.alexeypostnov.cookflow.core.domain.model.Recipe
import ru.alexeypostnov.cookflow.core.domain.repository.RecipesRepository

interface PostRecipeUseCase {
    suspend operator fun invoke(recipe: Recipe): Result<Unit>
}

class PostRecipeUseCaseImpl(
    private val repository: RecipesRepository
): PostRecipeUseCase {
    override suspend fun invoke(recipe: Recipe) =
        repository.postRecipe(recipe)
}