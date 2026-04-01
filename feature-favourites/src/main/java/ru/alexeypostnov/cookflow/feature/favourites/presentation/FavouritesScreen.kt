package ru.alexeypostnov.cookflow.feature.favourites.presentation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun FavouritesScreen(
    onRecipeClick: (recipeId: Int) -> Unit
) {
    FavouritesScreenContent(
        onRecipeClick = onRecipeClick
    )
}

@Composable
fun FavouritesScreenContent(
    onRecipeClick: (recipeId: Int) -> Unit
) {
    Text("Избранное")
}

@Composable
@Preview
fun FavouritesScreenPreview() {
    FavouritesScreenContent(
        onRecipeClick = {  }
    )
}