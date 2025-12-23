package com.example.tbc_collab_android.presentation.screen.create_account.mapper

import com.example.tbc_collab_android.domain.model.create_account.CreateAccountRequest
import com.example.tbc_collab_android.presentation.screen.create_account.model.CreateAccountRequestUi

fun CreateAccountRequestUi.toDomain(): CreateAccountRequest{
    return CreateAccountRequest(
        email = email,
        password = password,
        firstName = firstName,
        lastName = lastName,
        phoneNumber = phoneNumber,
        department = department,
        password2 = password2,
        agreeToTerms = agreeToTerms,
        isDepartmentSelected = isDepartmentSelected,
        isPhoneNumberChecked = isPhoneNumberChecked
    )
}