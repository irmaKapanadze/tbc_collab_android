package com.example.tbc_collab_android.presentation.screen.create_account

import com.example.tbc_collab_android.domain.use_case.CreateAccountUseCase
import com.example.tbc_collab_android.presentation.common.BaseViewModel
import com.example.tbc_collab_android.presentation.common.toGenericString
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class CreateAccountViewModel @Inject constructor(
    private val createAccountUseCase: CreateAccountUseCase,
) : BaseViewModel<CreateAccountState, CreateAccountSideEffect>(CreateAccountState()) {
    fun onEvent(event: CreateAccountEvent) {
        when (event) {
            is CreateAccountEvent.OnSendOtpClick -> {
                //...
            }

            is CreateAccountEvent.OnCreateAccountClick -> {
                createAccount(event.email, event.password)
            }

            is CreateAccountEvent.OnSignInClick -> {
                //...
            }
        }
    }

    private fun createAccount(email: String, password: String) {
        collectResource(
            flow = createAccountUseCase(email, password),
            onLoading = {
                updateState { copy(isLoading = true) }
            },
            onSuccess = {
                updateState { copy(isLoading = false) }
                sendSideEffect(CreateAccountSideEffect.NavigateToSignIn)
            },
            onError = { error ->
                updateState {
                    copy(
                        isLoading = false,
                    )
                }
                sendSideEffect(
                    CreateAccountSideEffect.ShowError(
                        error.toGenericString()
                    )
                )
            }
        )
    }
}