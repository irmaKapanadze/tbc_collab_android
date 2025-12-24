package com.example.tbc_collab_android.data.remote.service.me

import com.example.tbc_collab_android.data.remote.model.user.UserDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.POST

interface GetMeService {
    @GET("auth/me")
    suspend fun getMe(): Response<UserDto>
}