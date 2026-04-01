package ru.alexeypostnov.cookflow.feature.home.presentation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun HomeScreen(
    onRecipeClick: (recipeId: Int) -> Unit
) {
    HomeScreenContent(
        onRecipeClick = onRecipeClick
    )
}

@Composable
fun HomeScreenContent(
    onRecipeClick: (recipeId: Int) -> Unit
) {
    Text("Рецепты")
}

@Composable
@Preview
fun HomeScreenPreview() {
    HomeScreenContent(
        onRecipeClick = {  }
    )
}