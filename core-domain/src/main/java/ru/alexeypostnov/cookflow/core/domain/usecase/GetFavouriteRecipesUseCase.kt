package ru.alexeypostnov.cookflow.core.domain.usecase

import kotlinx.coroutines.flow.Flow
import ru.alexeypostnov.cookflow.core.domain.model.Recipe
import ru.alexeypostnov.cookflow.core.domain.repository.RecipesRepository

interface GetFavouriteRecipesUseCase {
    suspend operator fun invoke(): Flow<List<Recipe>>
}

class GetFavouriteRecipesUseCaseImpl(
    private val repository: RecipesRepository
): GetFavouriteRecipesUseCase {
    override suspend fun invoke(): Flow<List<Recipe>> =
        repository.getFavouriteRecipes()
}