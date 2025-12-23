package com.example.tbc_collab_android.presentation.screen.home.model

data class UpcomingEvent(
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