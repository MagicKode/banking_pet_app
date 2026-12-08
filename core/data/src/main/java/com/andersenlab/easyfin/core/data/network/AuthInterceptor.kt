package com.andersenlab.easyfin.core.data.network

import com.andersenlab.easyfin.core.domain.usecase.TokenUseCase
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class AuthInterceptor @Inject constructor(
    private val tokenUseCase: TokenUseCase
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        val path = originalRequest.url.encodedPath

        if (path.startsWith(PRODUCT_SERVICE_PATH)) {
            val token = runBlocking { tokenUseCase.invoke() }

            if (token != null) {
                val newRequest = originalRequest.newBuilder()
                    .addHeader(AUTHORIZATION_HEADER, "$BEARER_PREFIX$token")
                    .build()

                return chain.proceed(newRequest)
            }
        }

        return chain.proceed(originalRequest)
    }

    companion object {
        private const val PRODUCT_SERVICE_PATH = "/product-service/"
        private const val AUTHORIZATION_HEADER = "Authorization"
        private const val BEARER_PREFIX = "Bearer "
    }
}
