package com.example.tbc_collab_android.presentation.screen.home

import com.example.tbc_collab_android.domain.use_case.get_events.GetEventsUseCase
import com.example.tbc_collab_android.presentation.common.BaseViewModel
import com.example.tbc_collab_android.presentation.common.toGenericString
import com.example.tbc_collab_android.presentation.screen.home.mapper.toPresentation
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class EventsViewModel @Inject constructor(
    private val getEventsUseCase: GetEventsUseCase
) : BaseViewModel<HomeState, HomeEvent, HomeSideEffect>(
    initialState = HomeState()
) {

    override fun onEvent(event: HomeEvent) {
        when (event) {
            HomeEvent.LoadHome -> loadUpcomingEvents()
            is HomeEvent.EventClicked -> {
                emitSideEffect(
                    HomeSideEffect.NavigateToEventDetails(event.eventId)
                )
            }
        }
    }

    private fun loadUpcomingEvents() {
        handleResponse(
            apiCall = { getEventsUseCase() },
            onLoading = {
                updateState { copy(isLoading = true, errorMessage = null) }
            },
            onSuccess = { events ->
                updateState {
                    copy(
                        isLoading = false,
                        upcomingEvents = events.map { it.toPresentation() }
                    )
                }
            },
            onError = { error ->
                updateState { copy(isLoading = false) }
                emitSideEffect(
                    HomeSideEffect.ShowError(error.toGenericString())
                )
            }
        )
    }
}

