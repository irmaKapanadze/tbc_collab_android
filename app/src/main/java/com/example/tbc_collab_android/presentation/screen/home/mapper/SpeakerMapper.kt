package com.example.tbc_collab_android.presentation.screen.home.mapper

import com.example.tbc_collab_android.domain.model.event.Speaker
import com.example.tbc_collab_android.presentation.screen.home.model.SpeakerUi

fun Speaker.toPresentation(): SpeakerUi{
    return SpeakerUi(
        id = this.id,
        eventId = this.eventId,
        name = this.name,
        role = this.role,
        imageUrl = this.imageUrl
    )
}