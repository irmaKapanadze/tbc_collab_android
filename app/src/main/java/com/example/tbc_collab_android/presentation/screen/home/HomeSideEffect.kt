package com.example.tbc_collab_android.presentation.screen.home

import com.example.tbc_collab_android.presentation.common.GenericString

sealed interface HomeSideEffect {
    data class NavigateToEventDetails(val eventId: Int) : HomeSideEffect
    data class ShowError(val message: GenericString) : HomeSideEffect
}
