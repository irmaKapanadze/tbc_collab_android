package com.example.tbc_collab_android.data.remote.service.sign_in

import com.example.tbc_collab_android.data.remote.model.create_account.CreateAccountRequestDto
import com.example.tbc_collab_android.data.remote.model.create_account.CreateAccountResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

//this is idea as well
interface CreateAccountService {
    @POST("auth/register")
    suspend fun register(@Body request: CreateAccountRequestDto): Response<CreateAccountResponseDto>
}