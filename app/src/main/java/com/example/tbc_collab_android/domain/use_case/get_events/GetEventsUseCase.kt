package com.example.tbc_collab_android.domain.use_case.get_events

import com.example.tbc_collab_android.domain.common.DomainError
import com.example.tbc_collab_android.domain.common.Resource
import com.example.tbc_collab_android.domain.model.event.Event
import com.example.tbc_collab_android.domain.repository.GetEventsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetEventsUseCase @Inject constructor(
    private val repository: GetEventsRepository,
) {
    operator fun invoke(): Flow<Resource<List<Event>, DomainError>> {
        return repository.getEvents()
    }
}