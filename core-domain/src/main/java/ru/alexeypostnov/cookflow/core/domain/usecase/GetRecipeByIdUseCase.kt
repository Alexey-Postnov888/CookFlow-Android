package ru.alexeypostnov.cookflow.core.domain.usecase

import kotlinx.coroutines.flow.Flow
import ru.alexeypostnov.cookflow.core.domain.model.Recipe
import ru.alexeypostnov.cookflow.core.domain.repository.RecipesRepository

interface GetRecipeByIdUseCase {
    suspend operator fun invoke(recipeId: Int): Flow<Recipe?>
}

class GetRecipeByIdUseCaseImpl(
    private val repository: RecipesRepository
): GetRecipeByIdUseCase {
    override suspend fun invoke(recipeId: Int): Flow<Recipe?> =
        repository.getRecipeById(recipeId)
}