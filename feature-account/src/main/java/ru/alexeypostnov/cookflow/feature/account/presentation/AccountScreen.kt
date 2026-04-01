package ru.alexeypostnov.cookflow.feature.account.presentation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun AccountScreen() {
    AccountScreenContent()
}

@Composable
fun AccountScreenContent() {
    Text("Профиль")
}

@Composable
@Preview
fun AccountScreenPreview() {
    AccountScreenContent()
}