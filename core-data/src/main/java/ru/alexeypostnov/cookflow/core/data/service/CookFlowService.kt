package ru.alexeypostnov.cookflow.core.data.service

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import ru.alexeypostnov.cookflow.core.data.model.CookFlowResponse
import ru.alexeypostnov.cookflow.core.data.model.LoginRequest
import ru.alexeypostnov.cookflow.core.data.model.LoginResponse
import ru.alexeypostnov.cookflow.core.data.model.RecipeIdResponse
import ru.alexeypostnov.cookflow.core.data.model.RecipeRequest
import ru.alexeypostnov.cookflow.core.data.model.RecipeResponse
import ru.alexeypostnov.cookflow.core.data.model.RecipesResponse

interface CookFlowService {
    @POST("login")
    suspend fun login(
        @Body loginRequest: LoginRequest
    ): Response<LoginResponse>

    @GET("recipes")
    suspend fun getAllRecipes(): Response<RecipesResponse>

    @GET("recipes/{recipeId}")
    suspend fun getRecipeById(
        @Path("recipeId") recipeId: Int
    ): Response<RecipeIdResponse>

    @GET("recipes/categories/{categoryId}")
    suspend fun getRecipesByCategory(
        @Path("categoryId") categoryId: Int
    ): Response<RecipesResponse>

    @POST("recipes")
    suspend fun postRecipe(
        @Body recipeRequest: RecipeRequest
    ): Response<CookFlowResponse>

    @DELETE("recipes/{recipeId}")
    suspend fun deleteRecipeById(
        @Path("recipeId") recipeId: Int
    ): Response<CookFlowResponse>

    @GET("recipes/authors/{authorId}")
    suspend fun getRecipesByAuthorId(
        @Path("authorId") authorId: String
    ): Response<RecipesResponse>

    @GET("recipes/favourites")
    suspend fun getFavouriteRecipes(): Response<RecipesResponse>

    @POST("favourites/{recipeId}")
    suspend fun postFavouriteRecipe(
        @Path("recipeId") recipeId: Int
    ): Response<CookFlowResponse>

    @DELETE("favourites/{recipeId}")
    suspend fun deleteFavouriteRecipe(
        @Path("recipeId") recipeId: Int
    ): Response<CookFlowResponse>
}