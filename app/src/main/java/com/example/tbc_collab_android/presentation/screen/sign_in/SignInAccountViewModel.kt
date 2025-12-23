package com.example.tbc_collab_android.presentation.screen.sign_in

import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.lifecycle.viewModelScope
import com.example.tbc_collab_android.domain.datastore.PreferencesKeys
import com.example.tbc_collab_android.domain.use_case.datastore.SetPreferenceUseCase
import com.example.tbc_collab_android.domain.use_case.login.SignInAccountUseCase
import com.example.tbc_collab_android.presentation.common.BaseViewModel
import com.example.tbc_collab_android.presentation.common.toGenericString
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignInAccountViewModel @Inject constructor(
    private val signInAccountUseCase: SignInAccountUseCase,
    private val setPreferenceUseCase: SetPreferenceUseCase
) : BaseViewModel<SignInAccountState, SignInAccountEvent, SignInAccountSideEffect>(
    SignInAccountState()
) {
    override fun onEvent(event: SignInAccountEvent) {
        when (event) {
            SignInAccountEvent.OnForgotPasswordClick -> {
                //...
            }

            is SignInAccountEvent.OnSignInAccountClick -> {
                signInAccount(event.email, event.password,event.rememberMe)
            }

            SignInAccountEvent.OnSignUpClick -> {
                emitSideEffect(SignInAccountSideEffect.NavigateToCreateAccount)
            }
        }
    }

    private fun signInAccount(email: String, password: String,rememberMe:Boolean) {
        handleResponse(
            apiCall = { signInAccountUseCase(email, password) },

            onLoading = {
                updateState { copy(isLoading = true) }
            },

            onSuccess = {result->
                updateState { copy(isLoading = false) }
                if(rememberMe) {
                    viewModelScope.launch {
                        setPreferenceUseCase(
                            stringPreferencesKey(PreferencesKeys.ACCESS_TOKEN),
                            result.token
                        )
                    }
                }
                emitSideEffect(SignInAccountSideEffect.NavigateToHome)
            },

            onError = { error ->
                updateState { copy(isLoading = false) }
                emitSideEffect(
                    SignInAccountSideEffect.ShowError(
                        error.toGenericString()
                    )
                )
            }
        )
    }
}