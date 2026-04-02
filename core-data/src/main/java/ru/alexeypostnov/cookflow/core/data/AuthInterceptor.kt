package ru.alexeypostnov.cookflow.core.data

import android.util.Log
import okhttp3.Interceptor
import okhttp3.Response
import ru.alexeypostnov.cookflow.core.domain.SessionManager

class AuthInterceptor(
    private val sessionManager: SessionManager
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        val builder = originalRequest.newBuilder()

        sessionManager.getToken()?.let { token ->
            builder.addHeader("Authorization", "Bearer $token")
        }

        val response = chain.proceed(builder.build())

        if (response.code() == 401) {
            sessionManager.clearData()
            AuthEventBus.sendEvent(AuthEvent.UNAUTHORIZED)
        }

        return response
    }
}