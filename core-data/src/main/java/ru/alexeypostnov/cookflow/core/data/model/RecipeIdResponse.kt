package ru.alexeypostnov.cookflow.core.data.model

import com.google.gson.annotations.SerializedName

data class RecipeIdResponse(
    @SerializedName("success")
    val success: Boolean,
    @SerializedName("recipe")
    val recipe: RecipeResponse?
)
