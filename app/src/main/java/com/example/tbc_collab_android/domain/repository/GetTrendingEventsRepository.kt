package com.example.tbc_collab_android.domain.repository

import com.example.tbc_collab_android.domain.common.DomainError
import com.example.tbc_collab_android.domain.common.Resource
import com.example.tbc_collab_android.domain.model.trending_event.TrendingEvent
import kotlinx.coroutines.flow.Flow

interface GetTrendingEventsRepository {
    fun getTrendingEvents(): Flow<Resource<List<TrendingEvent>, DomainError>>
}