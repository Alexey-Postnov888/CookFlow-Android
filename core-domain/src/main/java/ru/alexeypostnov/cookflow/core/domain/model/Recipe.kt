package ru.alexeypostnov.cookflow.core.domain.model

data class Recipe(
    val id: Int = 0,
    val title: String,
    val imageUrl: String,
    val description: String,
    val ingredients: Map<String, String>,
    val steps: Map<String, String>,
    val authorId: String,
    val createdAt: String = "",
    val updatedAt: String = "",
    val categoryId: Int
) {
    companion object {
        fun empty(): Recipe = Recipe(
            id = 0,
            title = "",
            imageUrl = "",
            description = "",
            ingredients = mapOf<String, String>("" to ""),
            steps = mapOf<String, String>("" to ""),
            authorId = "",
            createdAt = "",
            updatedAt = "",
            categoryId = 0
        )
    }
}
