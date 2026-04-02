package ru.alexeypostnov.cookflow.core.domain.usecase

import kotlinx.coroutines.flow.Flow
import ru.alexeypostnov.cookflow.core.domain.model.Recipe
import ru.alexeypostnov.cookflow.core.domain.repository.RecipesRepository

interface GetRecipesByAuthorIdUseCase {
    suspend operator fun invoke(authorId: String): Flow<List<Recipe>>
}

class GetRecipesByAuthorIdUseCaseImpl(
    private val repository: RecipesRepository
): GetRecipesByAuthorIdUseCase {
    override suspend fun invoke(authorId: String): Flow<List<Recipe>> =
        repository.getRecipesByAuthorId(authorId)
}