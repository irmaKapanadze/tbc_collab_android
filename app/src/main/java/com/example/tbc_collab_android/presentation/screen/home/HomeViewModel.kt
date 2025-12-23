package com.example.tbc_collab_android.presentation.screen.home

import androidx.lifecycle.ViewModel
import com.example.tbc_collab_android.domain.use_case.get_events.GetEventsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class EventsViewModel @Inject constructor(
    private val getEventsUseCase: GetEventsUseCase
) : ViewModel() {

}
