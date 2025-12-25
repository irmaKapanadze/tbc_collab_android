package com.example.tbc_collab_android.presentation.screen.create_account

import com.example.tbc_collab_android.presentation.screen.create_account.model.DepartmentUi

sealed interface CreateAccountEvent {
    data class OnSendOtpClick(
        val number: String
    ) : CreateAccountEvent
    data class OnOtpChanged(val value: String) : CreateAccountEvent
    data class OnCreateAccountClick(
        val email: String,
        val password: String,
        val password2: String,
        val firstName: String,
        val lastName: String,
        val phoneNumber: String,
        val department: String,
        val agreeToTerms: Boolean,
        val otpCode: String
    ) : CreateAccountEvent
    object OnSignInClick : CreateAccountEvent
    data object LoadDepartments : CreateAccountEvent

    data class OnDepartmentSelected(
        val department: DepartmentUi
    ) : CreateAccountEvent
}
