package com.example.tbc_collab_android.data.remote.service.trending_event

import com.example.tbc_collab_android.data.remote.model.trending_event.TrendingEventDto
import retrofit2.Response
import retrofit2.http.GET

interface GetTrendingEventsService {
    @GET("events/trending")
    suspend fun getTrendingEvents(): Response<List<TrendingEventDto>>
}