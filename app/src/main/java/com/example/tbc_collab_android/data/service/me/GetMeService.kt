package com.example.tbc_collab_android.data.service.me

import com.example.tbc_collab_android.data.model.user.UserDto
import retrofit2.Response
import retrofit2.http.POST

interface GetMeService {
    @POST("auth/me")
    suspend fun getMe(): Response<UserDto>
}