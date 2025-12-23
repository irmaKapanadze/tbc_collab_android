package com.example.tbc_collab_android.presentation.screen.create_account.model

data class CreateAccountRequestUi (
    val email: String,
    val password: String,
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val department: String,
    val password2:String,
    val agreeToTerms:Boolean,
    val isDepartmentSelected:Boolean,
    val isPhoneNumberChecked:Boolean
)
