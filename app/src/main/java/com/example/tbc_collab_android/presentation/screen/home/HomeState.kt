package com.example.tbc_collab_android.presentation.screen.home

import com.example.tbc_collab_android.presentation.screen.home.model.TrendingEventUi
import com.example.tbc_collab_android.presentation.screen.home.model.UpcomingEvent

data class HomeState(
    val trendingEvents: List<TrendingEventUi> = emptyList(),
    val isLoading: Boolean = false
)


