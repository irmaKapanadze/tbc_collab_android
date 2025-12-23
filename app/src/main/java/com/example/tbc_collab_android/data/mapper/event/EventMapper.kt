package com.example.tbc_collab_android.data.mapper.event

import com.example.tbc_collab_android.data.model.event_model.EventDto
import com.example.tbc_collab_android.domain.model.event.Event
import kotlin.Int

fun EventDto.toDomain(): Event {
    return Event(
    id=id,
    title=title,
    startsAt=startsAt,
    endsAt=endsAt,
    imageUrl=imageUrl,
    location=location,
    eventTypeId=eventTypeId,
    eventTypeName=eventTypeName,
    myStatus=myStatus,
    totalRegistered=totalRegistered,
    spotsLeft=spotsLeft,
    capacity=capacity
    )
}