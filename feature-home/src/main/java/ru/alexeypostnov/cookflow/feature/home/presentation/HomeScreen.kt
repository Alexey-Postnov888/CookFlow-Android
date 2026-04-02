package ru.alexeypostnov.cookflow.feature.home.presentation

import android.media.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import coil3.compose.AsyncImagePainter
import coil3.compose.rememberAsyncImagePainter
import com.eygraber.compose.placeholder.PlaceholderHighlight
import com.eygraber.compose.placeholder.fade
import com.eygraber.compose.placeholder.material3.fade
import com.eygraber.compose.placeholder.material3.placeholder
import com.eygraber.compose.placeholder.material3.shimmer
import com.eygraber.compose.placeholder.placeholder
import com.eygraber.compose.placeholder.shimmer
import org.koin.androidx.compose.koinViewModel
import ru.alexeypostnov.cookflow.core.ui.components.ErrorComponent
import ru.alexeypostnov.cookflow.core.ui.components.LoadingComponent
import ru.alexeypostnov.cookflow.core.ui.model.RecipeUI

@Composable
fun HomeScreen(
    onRecipeClick: (recipeId: Int) -> Unit
) {
    val viewModel: HomeViewModel = koinViewModel()

    val recipes by viewModel.recipes.collectAsStateWithLifecycle()
    val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()
    val error by viewModel.error.collectAsStateWithLifecycle()

    HomeScreenContent(
        onRecipeClick = onRecipeClick,
        recipes = recipes,
        isLoading = isLoading,
        error = error
    )
}

@Composable
fun HomeScreenContent(
    onRecipeClick: (recipeId: Int) -> Unit,
    recipes: List<RecipeUI>,
    isLoading: Boolean,
    error: String?
) {
    val colorScheme = MaterialTheme.colorScheme
    ConstraintLayout(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        val (title, loadingComponent, errorComponent, recipesList) = createRefs()

        Text(
            "Рецепты",
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier
                .constrainAs(title) {
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                }
        )

        when {
            isLoading -> {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier
                        .constrainAs(loadingComponent) {
                            top.linkTo(title.bottom, margin = 20.dp)
                            bottom.linkTo(parent.bottom)
                            centerHorizontallyTo(parent)
                            height = Dimension.fillToConstraints
                        }
                ) {
                    items(3) { index ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp)
                                .placeholder(
                                    visible = isLoading,
                                    highlight = PlaceholderHighlight.fade(),
                                    shape = RoundedCornerShape(16.dp)
                                )
                        ) { }
                    }
                }
            }

            !error.isNullOrEmpty() -> {
                ErrorComponent(
                    error = error,
                    modifier = Modifier
                        .wrapContentSize()
                )
            }

            !isLoading && recipes.isEmpty() -> {
                ErrorComponent(
                    error = "Рецепты не найдены",
                    modifier = Modifier
                        .constrainAs(errorComponent) {
                            centerVerticallyTo(parent)
                            centerHorizontallyTo(parent)
                        }
                )
            }

            else -> {
                LazyColumn(
                    state = rememberLazyListState(),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier
                        .fillMaxSize()
                        .constrainAs(recipesList) {
                            top.linkTo(title.bottom, margin = 20.dp)
                            bottom.linkTo(parent.bottom)
                            centerHorizontallyTo(parent)
                            height = Dimension.fillToConstraints
                        }
                ) {
                    items(
                        items = recipes,
                        key = { recipe -> recipe.id }
                    ) {recipe ->
                        Card(
                            onClick = { onRecipeClick(recipe.id) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .wrapContentSize(),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Column() {
                                AsyncImage(
                                    model = "https://img.freepik.com/free-photo/grilled-steak-fresh-tomato-cooked-perfection-barbecue-generated-by-artificial-intelligence_188544-126620.jpg",
                                    contentDescription = "Фото рецепта",
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .height(115.dp)
                                        .clip(RoundedCornerShape(16.dp))
                                        .align(Alignment.CenterHorizontally),
                                    contentScale = ContentScale.Crop,
                                )

                                Column(
                                    verticalArrangement = Arrangement.spacedBy(3.dp),
                                    modifier = Modifier
                                        .padding(16.dp)
                                ) {
                                    Text(recipe.title, style = MaterialTheme.typography.titleMedium)
                                    Text(recipe.description, style = MaterialTheme.typography.labelMedium)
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
fun HomeScreenPreview() {
    HomeScreenContent(
        onRecipeClick = { },
        recipes = listOf(
            RecipeUI(
                id = 0,
                title = "Рецепт 1",
                imageUrl = "",
                description = "Пупупупупупуппупупупупупупупупуппупупупупупупупупупупупупуппу",
                ingredients = mapOf("Мука" to "400 гр"),
                steps = mapOf("Шаг 1" to "Что-то"),
                authorId = "",
                createdAt = "",
                updatedAt = "",
                categoryId = 0
            ),
            RecipeUI(
                id = 1,
                title = "Рецепт 2",
                imageUrl = "",
                description = "Пупупупупупуппупупупупупупупупуппупупупупупупупупупупупупуппу",
                ingredients = mapOf("Мука" to "400 гр"),
                steps = mapOf("Шаг 1" to "Что-то"),
                authorId = "",
                createdAt = "",
                updatedAt = "",
                categoryId = 1
            )
        ),
        isLoading = true,
        error = "",
    )
}