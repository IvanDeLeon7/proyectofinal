package com.example.proyectoparcial.data.remote

import com.example.proyectoparcial.data.local.TokenManager
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class AuthInterceptor @Inject constructor(
    private val tokenManager: TokenManager
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val path = request.url.encodedPath
        if (path.contains("/auth/")) {
            return chain.proceed(request)
        }

        val token = runBlocking { tokenManager.token.first() }

        val newRequest = if (!token.isNullOrBlank()) {
            request.newBuilder()
                .addHeader("Authorization", "Bearer $token")
                .build()
        } else {
            request
        }

        val response = chain.proceed(newRequest)

        // Token is stale or invalid — clear the session so the app redirects to Login
        if (response.code == 401) {
            runBlocking { tokenManager.clearSession() }
        }

        return response
    }
}
