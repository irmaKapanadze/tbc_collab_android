package com.example.tbc_collab_android.presentation.screen.sign_in

import com.example.tbc_collab_android.domain.use_case.SignInAccountUseCase
import com.example.tbc_collab_android.presentation.common.BaseViewModel
import com.example.tbc_collab_android.presentation.common.toGenericString
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class SignInAccountViewModel @Inject constructor(
    private val signInAccountUseCase: SignInAccountUseCase,
) : BaseViewModel<SignInAccountState, SignInAccountSideEffect>(SignInAccountState()) {
    fun onEvent(event: SignInAccountEvent) {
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
        collectResource(
            flow = signInAccountUseCase(email, password),
            onLoading = {
                updateState { copy(isLoading = true) }
            },
            onSuccess = {
                updateState { copy(isLoading = false) }
                sendSideEffect(SignInAccountSideEffect.NavigateToHome)
            },
            onError = { error ->
                updateState {
                    copy(
                        isLoading = false,
                    )
                }
                sendSideEffect(
                    SignInAccountSideEffect.ShowError(
                        error.toGenericString()
                    )
                )
            }
        )
    }
}