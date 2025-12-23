package com.example.tbc_collab_android.domain.repository

import com.example.tbc_collab_android.domain.common.DomainError
import com.example.tbc_collab_android.domain.common.Resource
import com.example.tbc_collab_android.domain.common.ResourceError
import com.example.tbc_collab_android.domain.model.event.Event
import kotlinx.coroutines.flow.Flow

interface GetEventsRepository {
    fun getEvents(): Flow<Resource<List<Event>, DomainError>>
}