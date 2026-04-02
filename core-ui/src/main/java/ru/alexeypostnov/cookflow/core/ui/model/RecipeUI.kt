package ru.alexeypostnov.cookflow.core.ui.model

data class RecipeUI(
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
        fun empty() =
            RecipeUI(
                id = 0,
                title = "",
                imageUrl = "",
                description = "",
                ingredients = mapOf("" to ""),
                steps = mapOf("" to ""),
                authorId = "",
                createdAt = "",
                updatedAt = "",
                categoryId = 0
            )
    }
}
