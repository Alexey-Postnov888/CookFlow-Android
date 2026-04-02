package ru.alexeypostnov.cookflow.core.data.mapper

import ru.alexeypostnov.cookflow.core.data.model.LoginRequest
import ru.alexeypostnov.cookflow.core.data.model.LoginResponse
import ru.alexeypostnov.cookflow.core.domain.model.LoginResponse as LoginResponseDomain
import ru.alexeypostnov.cookflow.core.domain.model.Login

fun Login.toRequest(): LoginRequest = LoginRequest(
    username = username,
    password = password
)

fun LoginRequest.toDomain(): Login = Login(
    username = username,
    password = password
)

fun LoginResponse.toDomain(): LoginResponseDomain = LoginResponseDomain(
    accessToken = accessToken,
    expiresIn = expiresIn,
    refreshExpiresIn = refreshExpiresIn,
    refreshToken = refreshToken
)