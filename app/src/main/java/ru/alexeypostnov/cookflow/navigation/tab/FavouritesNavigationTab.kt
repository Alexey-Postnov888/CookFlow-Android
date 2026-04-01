package ru.alexeypostnov.cookflow.navigation.tab

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.res.stringResource
import cafe.adriel.voyager.navigator.tab.Tab
import cafe.adriel.voyager.navigator.tab.TabOptions
import ru.alexeypostnov.cookflow.R
import ru.alexeypostnov.cookflow.core.ui.composition.LocalRecipeClick
import ru.alexeypostnov.cookflow.feature.favourites.presentation.FavouritesScreen

class FavouritesNavigationTab: Tab {
    override val options: TabOptions
        @Composable
        get() {
            val title = stringResource(R.string.favouritesTabTitle)
            val icon = rememberVectorPainter(Icons.Rounded.Bookmark)
            return remember {
                TabOptions(
                    index = 1u,
                    title = title,
                    icon = icon
                )
            }
        }

    @Composable
    override fun Content() {
        val onRecipeClick = LocalRecipeClick.current

        FavouritesScreen(
            onRecipeClick = onRecipeClick
        )
    }
}