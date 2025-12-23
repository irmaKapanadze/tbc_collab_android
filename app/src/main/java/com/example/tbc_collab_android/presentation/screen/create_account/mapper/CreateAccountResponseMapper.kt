package com.example.tbc_collab_android.presentation.screen.create_account.mapper

import com.example.tbc_collab_android.domain.model.create_account.CreateAccountResponse
import com.example.tbc_collab_android.presentation.screen.create_account.model.CreateAccountResponseUi

fun CreateAccountResponse.toPresentation(): CreateAccountResponseUi {
    return CreateAccountResponseUi(
        token = token,
        userId = userId,
        email = email,
        firstName = firstName,
        lastName = lastName,
        role = role,
        expiresAt = expiresAt
    )
}