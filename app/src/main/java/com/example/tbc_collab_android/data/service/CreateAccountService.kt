package com.example.tbc_collab_android.data.service

import com.example.tbc_collab_android.data.model.create_account_model.CreateAccountRequestDto
import com.example.tbc_collab_android.data.model.create_account_model.CreateAccountResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

//this is idea as well
interface CreateAccountService {
    @POST("auth/register")
    suspend fun register(@Body request: CreateAccountRequestDto): Response<CreateAccountResponseDto>
}
