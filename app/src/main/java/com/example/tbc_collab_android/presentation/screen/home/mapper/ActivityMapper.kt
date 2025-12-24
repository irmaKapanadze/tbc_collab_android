package com.example.tbc_collab_android.presentation.screen.home.mapper

import com.example.tbc_collab_android.domain.model.event.Activity
import com.example.tbc_collab_android.presentation.screen.home.model.ActivityUi

fun Activity.toPresentation(): ActivityUi {
    return ActivityUi(
        id = this.id,
        eventId = this.eventId,
        title = this.title,
        description = this.description,
        startTime = this.startTime,
        durationMinutes = this.durationMinutes,
        location = this.location
    )
}