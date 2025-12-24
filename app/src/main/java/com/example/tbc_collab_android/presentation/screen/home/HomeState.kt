package com.example.tbc_collab_android.presentation.screen.home

import com.example.tbc_collab_android.presentation.screen.home.model.TrendingEventUi
import com.example.tbc_collab_android.presentation.screen.home.model.UpcomingEvent

data class HomeState(
    val isUpcomingLoading: Boolean = false,
    val isTrendingLoading: Boolean = false,
    val upcomingEvents: List<UpcomingEvent> = emptyList(),
    val trendingEvents: List<TrendingEventUi> = emptyList(),
    val errorMessage: String? = null,
    val userName:String?=null
)
