package com.example.tbc_collab_android.presentation.screen.home.mapper

import com.example.tbc_collab_android.domain.model.event.Event
import com.example.tbc_collab_android.presentation.screen.home.model.UpcomingEvent
import kotlin.Int

fun Event.toPresentation(): UpcomingEvent{
    return UpcomingEvent(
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
        capacity=capacity)
}