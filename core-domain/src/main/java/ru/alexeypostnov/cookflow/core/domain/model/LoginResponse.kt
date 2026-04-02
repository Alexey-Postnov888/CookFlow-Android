package ru.alexeypostnov.cookflow.core.domain.model

data class LoginResponse(
    val accessToken: String,
    val expiresIn: Int,
    val refreshExpiresIn: Int,
    val refreshToken: String
) {
    companion object {
        fun empty() = LoginResponse(
            accessToken = "",
            expiresIn = 0,
            refreshExpiresIn = 0,
            refreshToken = ""
        )
    }
}
