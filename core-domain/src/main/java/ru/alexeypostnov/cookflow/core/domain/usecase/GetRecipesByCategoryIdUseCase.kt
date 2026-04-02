package ru.alexeypostnov.cookflow.core.domain.usecase

import kotlinx.coroutines.flow.Flow
import ru.alexeypostnov.cookflow.core.domain.model.Recipe
import ru.alexeypostnov.cookflow.core.domain.repository.RecipesRepository

interface GetRecipesByCategoryUseCase {
    suspend operator fun invoke(categoryId: Int): Flow<List<Recipe>>
}

class GetRecipesByCategoryUseCaseImpl(
    private val repository: RecipesRepository
): GetRecipesByCategoryUseCase {
    override suspend fun invoke(categoryId: Int): Flow<List<Recipe>> =
        repository.getRecipesByCategoryId(categoryId)
}