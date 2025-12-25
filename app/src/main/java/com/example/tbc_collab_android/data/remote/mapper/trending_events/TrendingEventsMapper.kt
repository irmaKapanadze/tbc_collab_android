package com.example.tbc_collab_android.data.remote.mapper.trending_events

import com.example.tbc_collab_android.data.remote.model.trending_event.TrendingEventDto
import com.example.tbc_collab_android.domain.model.trending_event.TrendingEvent

fun TrendingEventDto.toDomain(): TrendingEvent {
    return TrendingEvent(
        id = id,
        title = title,
        startDateTime = startDateTime,
        imageUrl = imageUrl
    )
}