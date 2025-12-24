package com.example.tbc_collab_android.data.remote.service.event

import com.example.tbc_collab_android.data.remote.model.event.EventDto
import retrofit2.Response
import retrofit2.http.GET

interface GetEventsService {
    @GET("events/me")
    suspend fun getEvents(): Response<List<EventDto>>
}