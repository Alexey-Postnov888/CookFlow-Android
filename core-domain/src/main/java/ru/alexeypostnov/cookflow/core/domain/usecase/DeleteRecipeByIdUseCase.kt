package ru.alexeypostnov.cookflow.core.domain.usecase

import ru.alexeypostnov.cookflow.core.domain.repository.RecipesRepository

interface DeleteRecipeByIdUseCase {
    suspend operator fun invoke(recipeId: Int): Result<Unit>
}

class DeleteRecipeByIdUseCaseImpl(
    private val repository: RecipesRepository
): DeleteRecipeByIdUseCase {
    override suspend fun invoke(recipeId: Int): Result<Unit> =
        repository.deleteRecipeById(recipeId)
}