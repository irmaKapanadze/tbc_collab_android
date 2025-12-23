package com.example.tbc_collab_android.presentation.screen.create_account

import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.lifecycle.viewModelScope
import com.example.tbc_collab_android.domain.datastore.PreferencesKeys
import com.example.tbc_collab_android.domain.datastore.PreferencesKeys.ACCESS_TOKEN
import com.example.tbc_collab_android.domain.use_case.datastore.SetPreferenceUseCase
import com.example.tbc_collab_android.domain.use_case.register.CreateAccountUseCase
import com.example.tbc_collab_android.presentation.common.BaseViewModel
import com.example.tbc_collab_android.presentation.common.toGenericString
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CreateAccountViewModel @Inject constructor(
    private val createAccountUseCase: CreateAccountUseCase,
    //   private val getDepartmentsUseCase:GetDepartmentsUseCase
    private val setPreferenceUseCase: SetPreferenceUseCase,
) : BaseViewModel<CreateAccountState, CreateAccountEvent, CreateAccountSideEffect>(
    CreateAccountState()
) {
    override fun onEvent(event: CreateAccountEvent) {
        when (event) {
            is CreateAccountEvent.OnSendOtpClick -> {
                //...
            }

            is CreateAccountEvent.OnCreateAccountClick -> {
                createAccount(
                    event.email,
                    event.password,
                    event.firstName,
                    event.lastName,
                    event.phoneNumber,
                    event.department,
                    event.password2,
                    event.agreeToTerms,
                    event.isDepartmentSelected,
                    event.isPhoneNumberChecked
                )
            }

            is CreateAccountEvent.OnSignInClick -> {
                //...
            }
        }
    }

    private fun createAccount(
        email: String,
        password: String,
        firsName: String,
        lastName: String,
        phoneNumber: String,
        department: String,
        password2: String,
        agreeToTerms: Boolean,
        isDepartmentSelected: Boolean,
        isPhoneNumberChecked: Boolean,
    ) {
        handleResponse(
            apiCall = {
                createAccountUseCase(
                    email,
                    password,
                    firsName,
                    lastName,
                    phoneNumber,
                    department,
                    password2,
                    agreeToTerms,
                    isDepartmentSelected,
                    isPhoneNumberChecked
                )
            },

            onLoading = {
                updateState { copy(isLoading = true) }
            },

            onSuccess = { result ->
                updateState { copy(isLoading = false) }
                viewModelScope.launch {
                    setPreferenceUseCase(
                        stringPreferencesKey(PreferencesKeys.ACCESS_TOKEN),
                        result.token
                    )
                }
                emitSideEffect(CreateAccountSideEffect.NavigateToSignIn)
            },

            onError = { error ->
                updateState { copy(isLoading = false) }
                emitSideEffect(
                    CreateAccountSideEffect.ShowError(
                        error.toGenericString()
                    )
                )
            }
        )
    }
}