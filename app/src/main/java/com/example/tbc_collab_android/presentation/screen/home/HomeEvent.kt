package com.example.tbc_collab_android.presentation.screen.home

sealed interface HomeEvent {
    data object LoadTrendingEvents : HomeEvent
}
