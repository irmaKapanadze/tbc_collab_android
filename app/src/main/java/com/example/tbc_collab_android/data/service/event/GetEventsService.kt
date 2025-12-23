package com.example.tbc_collab_android.data.service.event

import com.example.tbc_collab_android.data.model.event.EventDto
import retrofit2.Response
import retrofit2.http.GET

interface GetEventsService {
    @GET("events")
    suspend fun getEvents(): Response<List<EventDto>>
}