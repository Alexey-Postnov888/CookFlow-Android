package ru.alexeypostnov.cookflow.core.data.model

import com.google.gson.annotations.SerializedName

data class RecipeRequest(
    @SerializedName("title")
    val title: String,
    @SerializedName("image_url")
    val imageUrl: String,
    @SerializedName("description")
    val description: String,
    @SerializedName("ingredients")
    val ingredients: Map<String, String>,
    @SerializedName("steps")
    val steps: Map<String, String>,
    @SerializedName("author_id")
    val authorId: String,
    @SerializedName("category_id")
    val categoryId: Int
)
