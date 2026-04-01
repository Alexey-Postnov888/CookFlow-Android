package ru.alexeypostnov.cookflow.navigation.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.tab.CurrentTab
import cafe.adriel.voyager.navigator.tab.LocalTabNavigator
import cafe.adriel.voyager.navigator.tab.Tab
import cafe.adriel.voyager.navigator.tab.TabNavigator
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import ru.alexeypostnov.cookflow.core.ui.composition.LocalRecipeClick
import ru.alexeypostnov.cookflow.navigation.tab.AccountNavigationTab
import ru.alexeypostnov.cookflow.navigation.tab.FavouritesNavigationTab
import ru.alexeypostnov.cookflow.navigation.tab.HomeNavigationTab
import kotlin.concurrent.atomics.AtomicBoolean
import kotlin.concurrent.atomics.ExperimentalAtomicApi

@Composable
private fun RowScope.TabNavigationItem(tab: Tab) {
    val tabNavigator = LocalTabNavigator.current

    NavigationBarItem(
        selected = tabNavigator.current == tab,
        onClick = { tabNavigator.current = tab },
        icon = {
            tab.options.icon?.let {
                Icon(
                    painter = it,
                    contentDescription = tab.options.title,
                )
            }
        },
        alwaysShowLabel = true,
        label = {
            Text(
                text = tab.options.title,
                style = MaterialTheme.typography.labelMedium,
            )
        },
//        colors = NavigationBarItemDefaults.colors(
//            selectedIconColor = Green,
//            selectedTextColor = Green,
//            unselectedIconColor = White,
//            unselectedTextColor = White,
//            indicatorColor = LightGray
//        )
    )
}

class MainTabsScreen: Screen {
    @OptIn(ExperimentalAtomicApi::class)
    @Composable
    override fun Content() {
        val homeTab = remember { HomeNavigationTab() }
        val favouritesTab = remember { FavouritesNavigationTab() }
        val accountTab = remember { AccountNavigationTab() }

        val navigator = LocalNavigator.current
        val scope = rememberCoroutineScope()

        val isNavigating = remember { AtomicBoolean(false) }

        val localRecipeClickHandler = remember<(recipeId: Int) -> Unit>(navigator) {
            { recipeId: Int ->
                if (isNavigating.compareAndSet(expectedValue = false, newValue = true)) {
                    scope.launch {
                        try {
                            navigator?.push(RecipeNavigationScreen(recipeId))
                        } catch (e: Exception) {
                            isNavigating.exchange(false)
                        } finally {
                            delay(500)
                            isNavigating.exchange(false)
                        }
                    }
                }
            }
        }

        CompositionLocalProvider(
            LocalRecipeClick provides localRecipeClickHandler
        ) {
            TabNavigator(homeTab) {
                Scaffold(
                    bottomBar = {
                        NavigationBar(
//                            containerColor = DarkGray,
                        ) {
                            TabNavigationItem(homeTab)
                            TabNavigationItem(favouritesTab)
                            TabNavigationItem(accountTab)
                        }
                    },
                    content = { innerPadding ->
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding)
                        ) {
                            CurrentTab()
                        }
                    }
                )
            }
        }
    }
}