package ru.alexeypostnov.cookflow.core.data

import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow

enum class AuthEvent {
    UNAUTHORIZED,
    LOGOUT
}

object AuthEventBus {
    private val _events = MutableSharedFlow<AuthEvent>(
        extraBufferCapacity = 1,
        onBufferOverflow = BufferOverflow.DROP_OLDEST
    )
    val events = _events.asSharedFlow()

    fun sendEvent(event: AuthEvent) {
        _events.tryEmit(event)
    }
}