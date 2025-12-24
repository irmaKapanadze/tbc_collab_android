package com.example.tbc_collab_android.presentation.screen.home

sealed interface HomeEvent {
    data object LoadHome : HomeEvent
    data class EventClicked(val eventId: Int) : HomeEvent
}