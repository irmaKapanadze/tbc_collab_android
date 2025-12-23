package com.example.tbc_collab_android.data.mapper

import com.example.tbc_collab_android.data.model.create_account_model.CreateAccountResponseDto
import com.example.tbc_collab_android.domain.model.create_account.CreateAccountResponse

fun CreateAccountResponseDto.toDomain(): CreateAccountResponse {
    return CreateAccountResponse(
        token = token,
        userId=userId,
        email=email,
        firstName=firstName,
        lastName=lastName,
        role=role,
        expiresAt=expiresAt
    )
}