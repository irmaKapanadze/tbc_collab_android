package com.example.tbc_collab_android.data.remote.interceptor

import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject
import com.example.tbc_collab_android.data.remote.retrofit.TokenProvider

class AuthInterceptor @Inject constructor(
    private val tokenProvider: TokenProvider
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {

        val token = tokenProvider.getToken()

        val request = chain.request()
            .newBuilder()
            .addHeader("x-api-key", "reqres-free-v1")
            .apply {
                if (!token.isNullOrEmpty()) {
                    addHeader("Authorization", "Bearer $token")
                }
            }
            .build()

        return chain.proceed(request)
    }
}
