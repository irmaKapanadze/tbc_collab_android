package com.example.tbc_collab_android.data.model.event_model

import kotlinx.serialization.Serializable

@Serializable
data class EventDto(
    val id: Int,
    val title: String,
    val startsAt: String,
    val endsAt: String,
    val imageUrl: String,
    val location: String,
    val eventTypeId: Int,
    val eventTypeName: String,
    val myStatus: String,
    val totalRegistered: Int,
    val spotsLeft: Int,
    val capacity: String,
)