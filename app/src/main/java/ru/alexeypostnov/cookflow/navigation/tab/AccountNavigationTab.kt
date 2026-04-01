package ru.alexeypostnov.cookflow.navigation.tab

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Person
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.res.stringResource
import cafe.adriel.voyager.navigator.tab.Tab
import cafe.adriel.voyager.navigator.tab.TabOptions
import ru.alexeypostnov.cookflow.R
import ru.alexeypostnov.cookflow.feature.account.presentation.AccountScreen

class AccountNavigationTab: Tab {
    override val options: TabOptions
        @Composable
        get() {
            val title = stringResource(R.string.accountTabTitle)
            val icon = rememberVectorPainter(Icons.Rounded.Person)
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
        AccountScreen()
    }
}