package com.example.tbc_collab_android.data.service.log_in

import com.example.tbc_collab_android.data.model.sign_in_account.SignInAccountRequestDto
import com.example.tbc_collab_android.data.model.sign_in_account.SignInAccountResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

//this is idea as well
interface SignInAccountService {
    @POST("auth/login")
    suspend fun login(@Body request: SignInAccountRequestDto): Response<SignInAccountResponseDto>
}