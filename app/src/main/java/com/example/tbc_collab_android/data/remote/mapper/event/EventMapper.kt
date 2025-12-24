package com.example.tbc_collab_android.data.remote.mapper.event

import com.example.tbc_collab_android.data.remote.model.event.EventDto
import com.example.tbc_collab_android.domain.model.event.Event

fun EventDto.toDomain(): Event {
    return Event(
        eventId = eventId,
        title = title,
        description = description,
        eventTypeName = eventTypeName,
        startDateTime = startDateTime,
        endDateTime = endDateTime,
        location = location.toDomain(),
        activities = activities.map { it.toDomain() },
        capacitySettings = capacitySettings.map { it.toDomain() },
        speakers = speakers.map { it.toDomain() },
        confirmedCount = confirmedCount,
        myStatus = myStatus,
        myPosition = myPosition
    )
}