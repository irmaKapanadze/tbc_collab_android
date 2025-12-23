package com.example.tbc_collab_android.data.service

import com.example.tbc_collab_android.data.model.create_account_model.CreateAccountResponseDto
import com.example.tbc_collab_android.data.model.sign_in_account_model.SignInAccountRequestDto
import com.example.tbc_collab_android.data.model.sign_in_account_model.SignInAccountResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

//this is idea as well
interface SignInAccountService {
    @POST("/api/Auth/login")
    suspend fun login(@Body request: SignInAccountRequestDto): Response<SignInAccountResponseDto>
}