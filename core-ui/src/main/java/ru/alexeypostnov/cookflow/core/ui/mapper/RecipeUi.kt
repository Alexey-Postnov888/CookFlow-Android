package ru.alexeypostnov.cookflow.core.ui.mapper

import ru.alexeypostnov.cookflow.core.domain.model.Recipe
import ru.alexeypostnov.cookflow.core.ui.model.RecipeUI

fun Recipe.toUi(): RecipeUI = RecipeUI(
    id = id,
    title = title,
    imageUrl = imageUrl,
    description = description,
    ingredients = ingredients,
    steps = steps,
    authorId = authorId,
    createdAt = createdAt,
    updatedAt = updatedAt,
    categoryId = categoryId
)

fun RecipeUI.toDomain(): Recipe = Recipe(
    id = id,
    title = title,
    imageUrl = imageUrl,
    description = description,
    ingredients = ingredients,
    steps = steps,
    authorId = authorId,
    createdAt = createdAt,
    updatedAt = updatedAt,
    categoryId = categoryId
)