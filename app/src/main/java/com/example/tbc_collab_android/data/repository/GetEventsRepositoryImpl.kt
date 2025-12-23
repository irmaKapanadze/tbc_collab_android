package com.example.tbc_collab_android.data.repository

import com.example.tbc_collab_android.data.common.HandleResponse
import com.example.tbc_collab_android.data.mapper.event.toDomain
import com.example.tbc_collab_android.data.mapper.mapResource
import com.example.tbc_collab_android.data.mapper.toDomainError
import com.example.tbc_collab_android.data.service.event.GetEventsService
import com.example.tbc_collab_android.domain.common.DomainError
import com.example.tbc_collab_android.domain.common.Resource
import com.example.tbc_collab_android.domain.common.Resource.*
import com.example.tbc_collab_android.domain.common.ResourceError
import com.example.tbc_collab_android.domain.model.event.Event
import com.example.tbc_collab_android.domain.repository.GetEventsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetEventsRepositoryImpl @Inject constructor(
    private val getEventsService: GetEventsService,
    private val handleResponse: HandleResponse,
) : GetEventsRepository {
    override fun getEvents(): Flow<Resource<List<Event>, DomainError>> {
        return handleResponse.safeApiCall {
            getEventsService.getEvents()
        }.mapResource { dtoList ->
            dtoList.map { it.toDomain() }
        }.map { resource ->
            when (resource) {
                is Success -> Success(resource.data)
                is Error -> Error(resource.error.toDomainError())
                is Loading -> Loading
            }
        }
    }
}