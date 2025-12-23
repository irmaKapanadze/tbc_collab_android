package com.example.tbc_collab_android.data.service

import com.example.tbc_collab_android.data.model.event_model.EventDto
import retrofit2.Response
import retrofit2.http.GET

interface GetEventsService {
    @GET("events")
    suspend fun getEvents(): Response<List<EventDto>>
}