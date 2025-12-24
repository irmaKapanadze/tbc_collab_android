package com.example.tbc_collab_android.data.remote.service.send_phone_number

import com.example.tbc_collab_android.data.remote.model.send_phone_number.SendPhoneNumberRequestDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface SendPhoneNumberService {
    @POST("auth/send-phone-code")
    suspend fun sendPhoneCode(
        @Body request: SendPhoneNumberRequestDto,
    ): Response<Unit>
}
