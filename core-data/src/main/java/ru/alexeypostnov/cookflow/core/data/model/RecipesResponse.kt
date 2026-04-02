package ru.alexeypostnov.cookflow.core.data.model

import com.google.gson.annotations.SerializedName

data class RecipesResponse(
    @SerializedName("success")
    val success: Boolean,
    @SerializedName("recipes")
    val recipes: List<RecipeResponse>?
)
