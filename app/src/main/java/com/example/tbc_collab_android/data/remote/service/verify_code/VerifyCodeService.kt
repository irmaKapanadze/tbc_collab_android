package com.example.tbc_collab_android.data.remote.service.verify_code

import com.example.tbc_collab_android.data.remote.model.verify_phone.VerifyPhoneRequestDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface VerifyCodeService {
    @POST("auth/verify-phone")
    suspend fun verifyPhoneNumber(
        @Body request: VerifyPhoneRequestDto
    ): Response<Unit>
}