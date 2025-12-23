package com.example.tbc_collab_android.data.mapper.event

import com.example.tbc_collab_android.data.model.event.EventDto
import com.example.tbc_collab_android.domain.model.event.Event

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