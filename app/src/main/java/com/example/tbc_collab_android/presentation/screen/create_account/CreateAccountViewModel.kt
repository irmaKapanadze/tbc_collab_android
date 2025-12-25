package com.example.tbc_collab_android.presentation.screen.create_account

import com.example.tbc_collab_android.domain.use_case.get_departments.GetDepartmentsUseCase
import com.example.tbc_collab_android.domain.use_case.register.CreateAccountUseCase
import com.example.tbc_collab_android.domain.use_case.send_phone_number.SendPhoneNumberUseCase
import com.example.tbc_collab_android.domain.use_case.verify_code.VerifyCodeUseCase
import com.example.tbc_collab_android.presentation.common.BaseViewModel
import com.example.tbc_collab_android.presentation.common.toGenericString
import com.example.tbc_collab_android.presentation.screen.create_account.mapper.toPresentation
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class CreateAccountViewModel @Inject constructor(
    private val createAccountUseCase: CreateAccountUseCase,
    private val sendPhoneNumberUseCase: SendPhoneNumberUseCase,
    private val verifyCodeUseCase: VerifyCodeUseCase,
    private val getDepartmentsUseCase: GetDepartmentsUseCase
) : BaseViewModel<CreateAccountState, CreateAccountEvent, CreateAccountSideEffect>(
    CreateAccountState()
) {
    override fun onEvent(event: CreateAccountEvent) {
        when (event) {
            CreateAccountEvent.LoadDepartments -> {
                loadDepartments()
            }

            is CreateAccountEvent.OnDepartmentSelected -> {
                updateState {
                    copy(selectedDepartment = event.department)
                }
            }
            is CreateAccountEvent.OnSendOtpClick -> {
                sendPhoneNumber(event.number)
            }

            is CreateAccountEvent.OnOtpChanged -> {
                updateState { copy(otpCode = event.value) }
            }

            is CreateAccountEvent.OnCreateAccountClick -> {
                verifyAndCreateAccount(event)
            }

            is CreateAccountEvent.OnSignInClick -> {
                emitSideEffect(CreateAccountSideEffect.NavigateToSignIn)
            }
        }
    }

    private fun sendPhoneNumber(phoneNumber: String) {
        handleResponse(
            apiCall = {
                sendPhoneNumberUseCase(phoneNumber)
            },
            onLoading = {
                updateState { copy(isLoading = true) }
            },
            onSuccess = {
                updateState {
                    copy(
                        isLoading = false,
                        isOtpSent = true
                    )
                }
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


    private fun verifyAndCreateAccount(
        event: CreateAccountEvent.OnCreateAccountClick
    ) {
        val otpCode = state.value.otpCode
        val phoneNumber = event.phoneNumber

        handleResponse(
            apiCall = {
                verifyCodeUseCase(phoneNumber, otpCode)
            },
            onLoading = {
                updateState { copy(isLoading = true) }
            },
            onSuccess = {
                createAccount(event, otpCode)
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
    private fun createAccount(
        event: CreateAccountEvent.OnCreateAccountClick,
        otpCode: String
    ) {
        handleResponse(
            apiCall = {
                createAccountUseCase(
                    email = event.email,
                    password = event.password,
                    firstName = event.firstName,
                    lastName = event.lastName,
                    phoneNumber = event.phoneNumber,
                    department = event.department,
                    password2 = event.password2,
                    agreeToTerms = event.agreeToTerms,
                    otpCode = otpCode
                )
            },
            onLoading = {
                updateState { copy(isLoading = true) }
            },
            onSuccess = {
                updateState { copy(isLoading = false) }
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
    private fun loadDepartments() {
        handleResponse(
            apiCall = {
                getDepartmentsUseCase()
            },
            onLoading = {
                updateState { copy(isLoading = true) }
            },
            onSuccess = { departments ->
                updateState {
                    copy(
                        isLoading = false,
                        departments = departments.map { it.toPresentation() }
                    )
                }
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

