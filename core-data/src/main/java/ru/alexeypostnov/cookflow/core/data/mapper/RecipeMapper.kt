package ru.alexeypostnov.cookflow.core.data.mapper

import ru.alexeypostnov.cookflow.core.data.model.RecipeRequest
import ru.alexeypostnov.cookflow.core.data.model.RecipeResponse
import ru.alexeypostnov.cookflow.core.domain.model.Recipe

fun Recipe.toRequest(): RecipeRequest = RecipeRequest(
    title = title,
    imageUrl = imageUrl,
    description = description,
    ingredients = ingredients,
    steps = steps,
    authorId = authorId,
    categoryId = categoryId
)

fun Recipe.toResponse(): RecipeResponse = RecipeResponse(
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

fun RecipeRequest.toDomain() = Recipe(
    title = title,
    imageUrl = imageUrl,
    description = description,
    ingredients = ingredients,
    steps = steps,
    authorId = authorId,
    categoryId = categoryId,
)

fun RecipeResponse.toDomain() = Recipe(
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