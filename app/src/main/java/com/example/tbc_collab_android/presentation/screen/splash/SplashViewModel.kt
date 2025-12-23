package com.example.tbc_collab_android.presentation.screen.splash

import androidx.lifecycle.viewModelScope
import com.example.tbc_collab_android.domain.use_case.session.CheckUserSessionUseCase
import com.example.tbc_collab_android.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val checkUserSessionUseCase: CheckUserSessionUseCase,
) : BaseViewModel<SplashState, SplashEvent, SplashSideEffect>(
    initialState = SplashState(isLoading = true)
) {
    private var job: Job?=null
    override fun onEvent(event: SplashEvent) {
        when (event) {
            SplashEvent.CheckSession -> checkSession()
            SplashEvent.OnStopSplash->onStopSplash()
        }
    }
    private fun checkSession() {
        viewModelScope.launch {
            updateState { copy(isLoading = true) }
            delay(1500L)
            val isLoggedIn = checkUserSessionUseCase()
            if (isLoggedIn) {
                emitSideEffect(SplashSideEffect.NavigateToMain)
            } else {
                emitSideEffect(SplashSideEffect.NavigateToLogin)
            }
        }
    }

    private fun onStopSplash(){
        job?.cancel()
    }
}
