package com.example.tbc_collab_android.data.repository.trending_event

import android.util.Log
import com.example.tbc_collab_android.data.common.HandleResponse
import com.example.tbc_collab_android.data.remote.mapper.mapResource
import com.example.tbc_collab_android.data.remote.mapper.toDomainError
import com.example.tbc_collab_android.data.remote.service.trending_event.GetTrendingEventsService
import com.example.tbc_collab_android.domain.common.DomainError
import com.example.tbc_collab_android.domain.common.Resource
import com.example.tbc_collab_android.domain.model.trending_event.TrendingEvent
import com.example.tbc_collab_android.domain.repository.GetTrendingEventsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import com.example.tbc_collab_android.data.remote.mapper.trending_events.toDomain
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map


class GetTrendingEventsRepositoryImpl @Inject constructor(
    private val getTrendingEventsService: GetTrendingEventsService,
    private val handleResponse: HandleResponse
) : GetTrendingEventsRepository {
    override fun getTrendingEvents(): Flow<Resource<List<TrendingEvent>, DomainError>> {
        return handleResponse.safeApiCall {
            getTrendingEventsService.getTrendingEvents()
        }.mapResource { dtoList ->
            dtoList.map { it.toDomain() }
        }
            .map { resource ->
                when (resource) {
                    is Resource.Success -> Resource.Success(resource.data)
                    is Resource.Error -> Resource.Error(resource.error.toDomainError())
                    is Resource.Loading -> Resource.Loading
                }
            }
            .catch { e ->
                Log.e("TRENDING_REPO", "Flow error", e)
                emit(Resource.Error(DomainError.Unknown))
            }
    }
}