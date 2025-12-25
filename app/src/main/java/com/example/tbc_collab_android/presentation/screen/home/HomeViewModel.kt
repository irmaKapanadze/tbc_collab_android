package com.example.tbc_collab_android.presentation.screen.home

import android.util.Log
import com.example.tbc_collab_android.domain.use_case.get_events.GetTrendingEventsUseCase
import com.example.tbc_collab_android.presentation.common.BaseViewModel
import com.example.tbc_collab_android.presentation.common.GenericString
import com.example.tbc_collab_android.presentation.common.toGenericString
import com.example.tbc_collab_android.presentation.screen.home.mapper.toPresentation
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getTrendingEventsUseCase: GetTrendingEventsUseCase
) : BaseViewModel<HomeState, HomeEvent, HomeSideEffect>(
    initialState = HomeState()
) {

    override fun onEvent(event: HomeEvent) {
        when (event) {
            HomeEvent.LoadTrendingEvents -> loadTrendingEvents()
        }
    }

    private fun loadTrendingEvents() {
        handleResponse(
            apiCall = {
                Log.d("HOME_VM", "API call started")
                getTrendingEventsUseCase() },

            onLoading = {
                Log.d("HOME_VM", "Loading...")
                updateState { copy(isLoading = true) }
            },

            onSuccess = { events ->
                Log.d("HOME_VM", "Success, events size = ${events.size}")
                Log.d("HOME_VM", "Events = $events")
                updateState {
                    copy(
                        isLoading = false,
                        trendingEvents = events.map { it.toPresentation() }
                    )
                }
            },

            onError = { error ->
                Log.e("HOME_VM", "Error: $error")
                updateState { copy(isLoading = false) }
                emitSideEffect(
                    HomeSideEffect.ShowError(
                        error.toGenericString()
                    ))
            }
        )
    }
}
