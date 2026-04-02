package ru.alexeypostnov.cookflow.core.domain.usecase

import android.util.Log
import kotlinx.coroutines.flow.Flow
import ru.alexeypostnov.cookflow.core.domain.model.Recipe
import ru.alexeypostnov.cookflow.core.domain.repository.RecipesRepository

interface GetAllRecipesUseCase {
    suspend operator fun invoke(): Flow<List<Recipe>>
}

class GetAllRecipesUseCaseImpl(
    private val repository: RecipesRepository
): GetAllRecipesUseCase {
    override suspend fun invoke(): Flow<List<Recipe>> {
        return repository.getAllRecipes()
    }
}