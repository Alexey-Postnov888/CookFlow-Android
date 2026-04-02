package ru.alexeypostnov.cookflow.core.data.model

import com.google.gson.annotations.SerializedName

data class RecipeResponse(
    @SerializedName("id")
    val id: Int,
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
    @SerializedName("created_at")
    val createdAt: String,
    @SerializedName("updated_at")
    val updatedAt: String,
    @SerializedName("category_id")
    val categoryId: Int
)
