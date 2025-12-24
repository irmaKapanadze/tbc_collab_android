package com.example.tbc_collab_android.presentation.screen.home

import com.example.tbc_collab_android.presentation.screen.home.model.UpcomingEvent

data class HomeState(
    val isLoading: Boolean = false,
    val upcomingEvents: List<UpcomingEvent> = emptyList(),
    val errorMessage: String? = null
)