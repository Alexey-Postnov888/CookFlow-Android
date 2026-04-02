package ru.alexeypostnov.cookflow.core.domain.exception

sealed class CookFlowException(message: String): Exception(message) {
    class NoInternetException: CookFlowException("Connection failed")
    class UnauthorizedException: CookFlowException("Authorization is required")
    class AccessDeniedException: CookFlowException("Permission denied")
    data class UnknownException(val code: Int): CookFlowException("Internal Server error: $code")
}