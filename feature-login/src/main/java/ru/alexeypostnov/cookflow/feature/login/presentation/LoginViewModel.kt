package ru.alexeypostnov.cookflow.feature.login.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.alexeypostnov.cookflow.core.domain.SessionManager
import ru.alexeypostnov.cookflow.core.domain.model.Login
import ru.alexeypostnov.cookflow.core.domain.repository.RecipesRepository
import ru.alexeypostnov.cookflow.core.domain.usecase.LoginUseCase

class LoginViewModel(
    private val loginUseCase: LoginUseCase,
    private val sessionManager: SessionManager
) : ViewModel() {
    private val _username = MutableStateFlow<String>("")
    val username: StateFlow<String> get() = _username
    private val _password = MutableStateFlow<String>("")
    val password: StateFlow<String> get() = _password

    private val _loginSuccess = MutableSharedFlow<Unit>(extraBufferCapacity = 1)
    val loginSuccess = _loginSuccess.asSharedFlow()

    private val _error = MutableStateFlow<String?>("")
    val error: StateFlow<String?> get() = _error.asStateFlow()

    fun updateUsername(newUsername: String) {
        _username.value = newUsername
    }

    fun updatePassword(newPassword: String) {
        _password.value = newPassword
    }

    fun login() {
        viewModelScope.launch {
            try {
                val response = loginUseCase(Login(username.value, password.value))
                sessionManager.saveToken(response.accessToken)
                _loginSuccess.emit(Unit)
            } catch (e: Exception) {
                _error.value = "Ошибка входа"
            }
        }
    }
}