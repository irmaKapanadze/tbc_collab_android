package com.example.tbc_collab_android.presentation.common

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tbc_collab_android.domain.common.Resource
import com.example.tbc_collab_android.domain.common.ResourceError
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

abstract class BaseViewModel<S, E>(
    initialState: S,
) : ViewModel() {

    protected val _state = MutableStateFlow(initialState)
    val state: StateFlow<S> = _state

    protected val _sideEffect = Channel<E>(Channel.BUFFERED)
    val sideEffect: Flow<E> = _sideEffect.receiveAsFlow()

    protected fun updateState(reducer: S.() -> S) {
        _state.update { it.reducer() }
    }

    protected suspend fun sendSideEffect(effect: E) {
        _sideEffect.send(effect)
    }

    protected fun <T> collectResource(
        flow: Flow<Resource<T, ResourceError>>,
        onLoading: () -> Unit,
        onSuccess: suspend (T) -> Unit,
        onError: suspend (ResourceError) -> Unit
    ) {
        viewModelScope.launch {
            flow.collect { result ->
                when (result) {
                    is Resource.Loading -> onLoading()
                    is Resource.Success -> onSuccess(result.data)
                    is Resource.Error -> onError(result.error)
                }
            }
        }
    }

}