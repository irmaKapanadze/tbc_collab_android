package com.example.tbc_collab_android.presentation.screen.sign_in

import com.example.tbc_collab_android.domain.use_case.login.SignInAccountUseCase
import com.example.tbc_collab_android.presentation.common.BaseViewModel
import com.example.tbc_collab_android.presentation.common.toGenericString
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class SignInAccountViewModel @Inject constructor(
    private val signInAccountUseCase: SignInAccountUseCase,
) : BaseViewModel<SignInAccountState, SignInAccountEvent, SignInAccountSideEffect>(
    SignInAccountState()
) {
    override fun onEvent(event: SignInAccountEvent) {
        when (event) {
            SignInAccountEvent.OnForgotPasswordClick -> {
                //...
            }

            is SignInAccountEvent.OnSignInAccountClick -> {
                signInAccount(event.email, event.password)
            }

            SignInAccountEvent.OnSignUpClick -> {
                //...
            }
        }
    }

    private fun signInAccount(email: String, password: String) {
        handleResponse(
            apiCall = { signInAccountUseCase(email, password) },

            onLoading = {
                updateState { copy(isLoading = true) }
            },

            onSuccess = {
                updateState { copy(isLoading = false) }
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