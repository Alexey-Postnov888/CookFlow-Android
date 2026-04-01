package ru.alexeypostnov.cookflow.feature.login.presentation

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit
) {
    LoginScreenContent(
        onLoginSuccess = onLoginSuccess
    )
}

@Composable
fun LoginScreenContent(
    onLoginSuccess: () -> Unit
) {

}

@Composable
@Preview
fun LoginScreenPreview() {
    LoginScreenContent(
        onLoginSuccess = {  }
    )
}