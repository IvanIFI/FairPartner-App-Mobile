package com.ferrinsa.fairpartner.mobile.data.remote.interceptor

import com.ferrinsa.fairpartner.mobile.data.local.session.TokenManager
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class AuthInterceptor @Inject constructor(private val tokenManager: TokenManager) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        val url = originalRequest.url.encodedPath
        val token = tokenManager.getToken()

        val requestBuilder = originalRequest.newBuilder()
        val isPublicEndpoint = url.contains("/login") || url.contains("/register")

        if (!token.isNullOrEmpty() && !isPublicEndpoint) {
            requestBuilder.addHeader("Authorization", "Bearer $token")
        }

        return chain.proceed(requestBuilder.build())
    }
}