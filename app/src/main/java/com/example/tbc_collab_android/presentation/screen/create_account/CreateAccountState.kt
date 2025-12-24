package com.example.tbc_collab_android.presentation.screen.create_account

data class CreateAccountState(
    val isLoading: Boolean = false,
    val otpCode: String = "",
    val isOtpSent: Boolean = false
)
