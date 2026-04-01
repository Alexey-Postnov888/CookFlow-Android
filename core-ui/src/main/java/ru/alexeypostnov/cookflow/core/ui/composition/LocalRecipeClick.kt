package ru.alexeypostnov.cookflow.core.ui.composition

import androidx.compose.runtime.staticCompositionLocalOf

val LocalRecipeClick = staticCompositionLocalOf<(recipeId: Int) -> Unit> {
    error("LocalRecipeClickHandler is not provided")
}