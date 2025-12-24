package com.example.tbc_collab_android.data.remote.mapper.event

import com.example.tbc_collab_android.data.remote.model.event.SpeakerDto
import com.example.tbc_collab_android.domain.model.event.Speaker

fun SpeakerDto.toDomain(): Speaker {
    return Speaker(
        id = id,
        eventId = eventId,
        name = name,
        role = role,
        imageUrl = imageUrl
    )
}