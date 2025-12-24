package com.example.tbc_collab_android.domain.use_case.get_events

import com.example.tbc_collab_android.domain.common.DomainError
import com.example.tbc_collab_android.domain.common.Resource
import com.example.tbc_collab_android.domain.model.trending_event.TrendingEvent
import com.example.tbc_collab_android.domain.repository.GetTrendingEventsRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow


class GetTrendingEventsUseCase @Inject constructor(
    private val getTrendingEventsRepository: GetTrendingEventsRepository,
) {
    operator fun invoke(): Flow<Resource<List<TrendingEvent>, DomainError>> {
        return getTrendingEventsRepository.getTrendingEvents()
    }
}