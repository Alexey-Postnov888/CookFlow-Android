package ru.alexeypostnov.cookflow.feature.recipe.presentation

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import coil3.compose.AsyncImage
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf
import ru.alexeypostnov.cookflow.core.ui.model.RecipeUI

@Composable
fun RecipeScreen(recipeId: Int) {
    val viewModel: RecipeViewModel = koinViewModel(parameters = { parametersOf(recipeId) })

    val recipe by viewModel.recipe.collectAsStateWithLifecycle()
    val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()
    val error by viewModel.error.collectAsStateWithLifecycle()

    val navigator = LocalNavigator.currentOrThrow

    RecipeScreenContent(
        recipe = recipe,
        isLoading = isLoading,
        error = error,
        onBackClick = { navigator.pop() }
    )
}

@Composable
fun RecipeScreenContent(
    recipe: RecipeUI,
    isLoading: Boolean,
    error: String?,
    onBackClick: () -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme

    Scaffold(modifier = Modifier
        .fillMaxSize()
        .background(colorScheme.background)
    ) { innerPadding ->
        ConstraintLayout(
            modifier = Modifier
                .padding(innerPadding)
        ) {
            val (backBtn, imageCover, contentContainerWrap, contentContainer) = createRefs()
            AsyncImage(
                model = "https://img.freepik.com/free-photo/grilled-steak-fresh-tomato-cooked-perfection-barbecue-generated-by-artificial-intelligence_188544-126620.jpg",
                contentDescription = "Фото рецепта",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
                    .constrainAs(imageCover) {
                        top.linkTo(parent.top)
                        start.linkTo(parent.start)
                    },
                contentScale = ContentScale.Crop
            )
            IconButton(
                onClick = onBackClick,
                modifier = Modifier
                    .constrainAs(backBtn) {
                        top.linkTo(parent.top, margin = 16.dp)
                        start.linkTo(parent.start, margin = 16.dp)
                    },
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = colorScheme.surfaceContainer,
                    contentColor = colorScheme.onSurface
                )
            ) {
                Icon(
                    painter = rememberVectorPainter(Icons.Rounded.ArrowBack),
                    contentDescription = "Назад"
                )
            }

            LazyColumn (
                modifier = Modifier
                    .padding(16.dp)
                    .constrainAs(contentContainerWrap) {
                        top.linkTo(imageCover.bottom)
                        start.linkTo(parent.start)
                    }
            ) {
                item {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(25.dp)
                    ) {
                        Text(recipe.title, style = MaterialTheme.typography.displaySmall)

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(IntrinsicSize.Min)
                                .padding(vertical = 8.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .width(4.dp)
                                    .clip(MaterialTheme.shapes.medium)
                                    .background(colorScheme.onSurface)
                            )

                            Text(
                                recipe.description,
                                style = MaterialTheme.typography.labelLarge
                            )
                        }

                        Column(
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text("Ингредиенты", style = MaterialTheme.typography.headlineMedium)

                            Column(
                                verticalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                recipe.ingredients.forEach { (ingredient, amount) ->
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text(ingredient, style = MaterialTheme.typography.bodyLarge)
                                        Text("-", style = MaterialTheme.typography.bodyLarge)
                                        Text(amount, style = MaterialTheme.typography.bodyLarge)
                                    }
                                }
                            }
                        }

                        Column(
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text("Ход готовки", style = MaterialTheme.typography.headlineMedium)

                            Column(
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                recipe.steps.forEach { (ingredient, amount) ->
                                    Column (
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text(ingredient, style = MaterialTheme.typography.headlineSmall)
                                        Text(amount, style = MaterialTheme.typography.bodyLarge)
                                    }
                                }
                            }
                        }
                    }
                }

            }
        }
    }
}

@Composable
@Preview
fun RecipeScreenPreview() {
    RecipeScreenContent(
        recipe = RecipeUI(
            id = 0,
            title = "Какой-то рецепт",
            imageUrl = "",
            description = "Пупупупупупуппупупупупупупупупупуппупупупупупупупупупупупупуппупупупупупупупупупупупупупуппупупупупупуппупупупуп",
            ingredients = mapOf(
                "Мука" to "400 гр",
                "Рис" to "200 гр",
                "Макароны" to "500 гр"
            ),
            steps = mapOf(
                "Шаг 1" to "Что-то сделать",
                "Шаг 2" to "Ммммммм",
                "Шаг 3" to "Готово"
            ),
            authorId = "",
            createdAt = "",
            updatedAt = "",
            categoryId = 1
        ),
        isLoading = false,
        error = "",
        onBackClick = {  }
    )
}