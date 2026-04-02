package ru.alexeypostnov.cookflow.core.data.repository

import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import ru.alexeypostnov.cookflow.core.data.mapper.toDomain
import ru.alexeypostnov.cookflow.core.data.mapper.toRequest
import ru.alexeypostnov.cookflow.core.data.service.CookFlowService
import ru.alexeypostnov.cookflow.core.domain.exception.CookFlowException
import ru.alexeypostnov.cookflow.core.domain.model.Login
import ru.alexeypostnov.cookflow.core.domain.model.LoginResponse
import ru.alexeypostnov.cookflow.core.domain.model.Recipe
import ru.alexeypostnov.cookflow.core.domain.repository.RecipesRepository
import java.net.HttpURLConnection

class RecipeRepositoryImpl(
    private val service: CookFlowService
): RecipesRepository {
    override suspend fun getAllRecipes(): Flow<List<Recipe>> = flow {
        try {
            val response = service.getAllRecipes()

            if (response.isSuccessful) {
                val recipesResponse = response.body()
                val recipesDTOs = recipesResponse?.recipes ?: emptyList()

                val recipes = recipesDTOs.map { it.toDomain() }

                emit(recipes)
            }
        } catch (e: Exception) {
            emit(emptyList())
        }
    }.flowOn(Dispatchers.IO)

    override suspend fun getRecipeById(recipeId: Int): Flow<Recipe> = flow {
        try {
            val response = service.getRecipeById(recipeId)

            if (response.isSuccessful) {
                val recipeResponse = response.body()
                val recipe = recipeResponse?.recipe?.toDomain() ?: Recipe.empty()

                emit(recipe)
            }
        } catch (e: Exception) {
            Log.i("recipe", "${e}")
            emit(Recipe.empty())
        }
    }

    override suspend fun getRecipesByCategoryId(categoryId: Int): Flow<List<Recipe>> = flow {
        try {
            val response = service.getRecipesByCategory(categoryId)

            if (response.isSuccessful) {
                val recipesResponse = response.body()
                val recipeDTOs = recipesResponse?.recipes ?: emptyList()
                val recipes = recipeDTOs.map { it.toDomain() }

                emit(recipes)
            }
        } catch (e: Exception) {
            emit(emptyList())
        }
    }

    override suspend fun postRecipe(recipe: Recipe): Result<Unit> =
        try {
            val response = service.postRecipe(recipe.toRequest())

            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                when (response.code()) {
                    HttpURLConnection.HTTP_UNAUTHORIZED -> Result.failure(CookFlowException.UnauthorizedException())
                    HttpURLConnection.HTTP_FORBIDDEN -> Result.failure(CookFlowException.AccessDeniedException())
                    else -> {
                        Result.failure(CookFlowException.UnknownException(response.code()))
                    }
                }
            }
        } catch (e: Exception) {
            Result.failure(CookFlowException.NoInternetException())
        }

    override suspend fun deleteRecipeById(recipeId: Int): Result<Unit> =
        try {
            val response = service.deleteRecipeById(recipeId)

            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                when (response.code()) {
                    HttpURLConnection.HTTP_UNAUTHORIZED -> Result.failure(CookFlowException.UnauthorizedException())
                    HttpURLConnection.HTTP_FORBIDDEN -> Result.failure(CookFlowException.AccessDeniedException())
                    else -> {
                        Result.failure(CookFlowException.UnknownException(response.code()))
                    }
                }
            }
        } catch (e: Exception) {
            Result.failure(CookFlowException.NoInternetException())
        }

    override suspend fun getRecipesByAuthorId(authorId: String): Flow<List<Recipe>> = flow {
        try {
            val response = service.getRecipesByAuthorId(authorId)

            if (response.isSuccessful) {
                val recipesResponse = response.body()
                val recipeDTOs = recipesResponse?.recipes ?: emptyList()
                val recipes = recipeDTOs.map { it.toDomain() }

                emit(recipes)
            }
        } catch (e: Exception) {
            emit(emptyList())
        }
    }

    override suspend fun getFavouriteRecipes(): Flow<List<Recipe>> = flow {
        try {
            val response = service.getFavouriteRecipes()

            if (response.isSuccessful) {
                val recipesResponse = response.body()
                val recipeDTOs = recipesResponse?.recipes ?: emptyList()
                val recipes = recipeDTOs.map { it.toDomain() }

                emit(recipes)
            }
        } catch (e: Exception) {
            emit(emptyList())
        }
    }

    override suspend fun postFavouriteRecipe(recipeId: Int): Result<Unit> =
        try {
            val response = service.postFavouriteRecipe(recipeId)

            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                when (response.code()) {
                    HttpURLConnection.HTTP_UNAUTHORIZED -> Result.failure(CookFlowException.UnauthorizedException())
                    HttpURLConnection.HTTP_FORBIDDEN -> Result.failure(CookFlowException.AccessDeniedException())
                    else -> {
                        Result.failure(CookFlowException.UnknownException(response.code()))
                    }
                }
            }
        } catch (e: Exception) {
            Result.failure(CookFlowException.NoInternetException())
        }

    override suspend fun deleteFavouriteRecipe(recipeId: Int): Result<Unit> =
        try {
            val response = service.deleteFavouriteRecipe(recipeId)

            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                when (response.code()) {
                    HttpURLConnection.HTTP_UNAUTHORIZED -> Result.failure(CookFlowException.UnauthorizedException())
                    HttpURLConnection.HTTP_FORBIDDEN -> Result.failure(CookFlowException.AccessDeniedException())
                    else -> {
                        Result.failure(CookFlowException.UnknownException(response.code()))
                    }
                }
            }
        } catch (e: Exception) {
            Result.failure(CookFlowException.NoInternetException())
        }

    override suspend fun login(login: Login): LoginResponse =
        try {
            val response = service.login(login.toRequest())

            if (response.isSuccessful) {
                val loginResponse = response.body()
                loginResponse?.toDomain() ?: LoginResponse.empty()
            } else {
                LoginResponse.empty()
            }
        } catch (e: Exception) {
            LoginResponse.empty()
        }
}