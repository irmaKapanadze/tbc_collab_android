package com.example.tbc_collab_android.presentation.common

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tbc_collab_android.domain.common.Resource
import com.example.tbc_collab_android.domain.common.ResourceError
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

abstract class BaseViewModel<State, Event, SideEffect>(
    initialState: State,
) : ViewModel() {
    protected val _state = MutableStateFlow(initialState)
    val state: StateFlow<State> = _state.asStateFlow()
    private val _sideEffect by lazy { Channel<SideEffect>() }
    val sideEffect: Flow<SideEffect> = _sideEffect.receiveAsFlow()
    open fun onEvent(event: Event) = Unit
    protected fun updateState(newState: State) {
        _state.update { newState }
    }

    protected fun updateState(block: State.() -> State) {
        _state.update(block)
    }

    protected fun ViewModel.emitSideEffect(effect: SideEffect) {
        viewModelScope.launch(Dispatchers.Main.immediate) {
            _sideEffect.send(effect)
        }
    }

    protected fun <D : Any, E : ResourceError> handleResponse(
        apiCall: () -> Flow<Resource<D, E>>,
        onSuccess: (D) -> Unit,
        onError: (E) -> Unit,
        onLoading: () -> Unit = {},
    ) {
        viewModelScope.launch {
            apiCall().collect { resource ->
                when (resource) {
                    is Resource.Success -> {
                        onSuccess(resource.data)
                    }

                    is Resource.Error -> {
                        onError(resource.error)
                    }

                    Resource.Loading -> {
                        onLoading()
                    }
                }
            }
        }
    }
}