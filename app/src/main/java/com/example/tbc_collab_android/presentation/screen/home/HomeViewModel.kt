package com.example.tbc_collab_android.presentation.screen.home

import android.util.Log
import com.example.tbc_collab_android.domain.use_case.get_events.GetEventsUseCase
import com.example.tbc_collab_android.domain.use_case.get_events.GetTrendingEventsUseCase
import com.example.tbc_collab_android.domain.use_case.me.GetMeUseCase
import com.example.tbc_collab_android.domain.use_case.send_phone_number.SendPhoneNumberUseCase
import com.example.tbc_collab_android.presentation.common.BaseViewModel
import com.example.tbc_collab_android.presentation.common.toGenericString
import com.example.tbc_collab_android.presentation.screen.home.mapper.toPresentation
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getEventsUseCase: GetEventsUseCase,
    private val getTrendingEventsUseCase: GetTrendingEventsUseCase,
    private val getMeUseCase: GetMeUseCase,
) : BaseViewModel<HomeState, HomeEvent, HomeSideEffect>(
    initialState = HomeState()
) {

    override fun onEvent(event: HomeEvent) {
        when (event) {
            HomeEvent.LoadHome -> loadEvents()
            is HomeEvent.EventClicked -> {
                emitSideEffect(
                    HomeSideEffect.NavigateToEventDetails(event.eventId)
                )
            }
        }
    }

    private fun loadEvents() {
        handleResponse(
            apiCall = { getMeUseCase() },
            onSuccess = { user ->
                updateState {
                    copy(userName = user.firstName)
                }
            },
            onError = {
                // ...
            }
        )
        handleResponse(
            apiCall = { getEventsUseCase() },
            onLoading = {
                updateState { copy(isUpcomingLoading = true) }
            },
            onSuccess = { events ->
                updateState {
                    copy(
                        isUpcomingLoading = false,
                        upcomingEvents = events.map { it.toPresentation() }
                    )
                }
            },
            onError = { error ->
                updateState { copy(isUpcomingLoading = false) }
                emitSideEffect(
                    HomeSideEffect.ShowError(error.toGenericString())
                )
            }
        )

        handleResponse(
            apiCall = { getTrendingEventsUseCase() },
            onLoading = {
                updateState { copy(isTrendingLoading = true) }
            },
            onSuccess = { events ->
                Log.d("HOME_VM", "Trending events size = ${events.size}")
                updateState {
                    copy(
                        isTrendingLoading = false,
                        trendingEvents = events.map { it.toPresentation() }
                    )
                }
            },
            onError = { error ->
                updateState { copy(isTrendingLoading = false) }
                emitSideEffect(
                    HomeSideEffect.ShowError(error.toGenericString())
                )
            }
        )
    }

}

