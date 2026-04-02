package ru.alexeypostnov.cookflow.core.domain.usecase

import ru.alexeypostnov.cookflow.core.domain.model.Login
import ru.alexeypostnov.cookflow.core.domain.model.LoginResponse
import ru.alexeypostnov.cookflow.core.domain.repository.RecipesRepository

interface LoginUseCase {
    suspend operator fun invoke(login: Login): LoginResponse
}

class LoginUseCaseImpl(
    private val repository: RecipesRepository
): LoginUseCase {
    override suspend fun invoke(login: Login): LoginResponse =
        repository.login(login)
}