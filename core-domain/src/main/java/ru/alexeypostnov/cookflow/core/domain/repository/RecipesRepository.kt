package ru.alexeypostnov.cookflow.core.domain.repository

import kotlinx.coroutines.flow.Flow
import ru.alexeypostnov.cookflow.core.domain.model.Login
import ru.alexeypostnov.cookflow.core.domain.model.LoginResponse
import ru.alexeypostnov.cookflow.core.domain.model.Recipe

interface RecipesRepository {
    suspend fun getAllRecipes(): Flow<List<Recipe>>
    suspend fun getRecipeById(recipeId: Int): Flow<Recipe>
    suspend fun getRecipesByCategoryId(categoryId: Int): Flow<List<Recipe>>
    suspend fun postRecipe(recipe: Recipe): Result<Unit>
    suspend fun deleteRecipeById(recipeId: Int): Result<Unit>
    suspend fun getRecipesByAuthorId(authorId: String): Flow<List<Recipe>>
    suspend fun getFavouriteRecipes(): Flow<List<Recipe>>
    suspend fun postFavouriteRecipe(recipeId: Int): Result<Unit>
    suspend fun deleteFavouriteRecipe(recipeId: Int): Result<Unit>
    suspend fun login(login: Login): LoginResponse
}