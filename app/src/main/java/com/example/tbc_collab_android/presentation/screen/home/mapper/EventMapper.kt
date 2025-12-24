package com.example.tbc_collab_android.presentation.screen.home.mapper

import com.example.tbc_collab_android.data.remote.mapper.event.toDomain
import com.example.tbc_collab_android.domain.model.event.Event
import com.example.tbc_collab_android.presentation.screen.home.model.UpcomingEvent
import kotlin.Int

fun Event.toPresentation(): UpcomingEvent{
    return UpcomingEvent(
        eventId = eventId,
        title = title,
        description = description,
        eventTypeName = eventTypeName,
        startDateTime = startDateTime,
        endDateTime = endDateTime,
        location = location.toPresentation(),
        activities = activities.map { it.toPresentation() },
        capacitySettings = capacitySettings.map { it.toPresentation() },
        speakers = speakers.map { it.toPresentation() },
        confirmedCount = confirmedCount,
        myStatus = myStatus,
        myPosition = myPosition
    )
}