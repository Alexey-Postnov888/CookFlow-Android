package ru.alexeypostnov.cookflow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.transitions.SlideTransition
import ru.alexeypostnov.cookflow.core.data.AuthEvent
import ru.alexeypostnov.cookflow.core.data.AuthEventBus
import ru.alexeypostnov.cookflow.core.ui.theme.CookFlowTheme
import ru.alexeypostnov.cookflow.navigation.screen.LoginNavigationScreen
import ru.alexeypostnov.cookflow.navigation.screen.MainTabsScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            val colorScheme = MaterialTheme.colorScheme

            CookFlowTheme {
                Box(
                    modifier = Modifier
                        .background(colorScheme.background)
                        .fillMaxSize()
                ) {
                    Navigator(
                        screen = LoginNavigationScreen()
                    ) { navigator ->
                        LaunchedEffect(Unit) {
                            AuthEventBus.events.collect { event ->
                                when (event) {
                                    AuthEvent.UNAUTHORIZED, AuthEvent.LOGOUT -> {
                                        navigator.replaceAll(LoginNavigationScreen())
                                    }
                                }
                            }
                        }

                        SlideTransition(navigator)
                    }
                }
            }
        }
    }
}