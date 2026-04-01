package ru.alexeypostnov.cookflow.navigation.screen

import androidx.compose.runtime.Composable
import cafe.adriel.voyager.core.screen.Screen
import ru.alexeypostnov.cookflow.feature.recipe.presentation.RecipeScreen

class RecipeNavigationScreen(
    private val recipeId: Int
): Screen {
    @Composable
    override fun Content() {
        RecipeScreen(
            recipeId = recipeId
        )
    }
}