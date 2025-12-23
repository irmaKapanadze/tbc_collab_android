package com.example.tbc_collab_android.data.mapper

import com.example.tbc_collab_android.data.model.create_account_model.CreateAccountRequestDto
import com.example.tbc_collab_android.domain.model.create_account.CreateAccountRequest
fun CreateAccountRequest.toDto(): CreateAccountRequestDto {
    return CreateAccountRequestDto(
        email = email,
        password = password,
        firstName = firstName,
        lastName = lastName,
        phoneNumber = phoneNumber,
        department = department,
    )
}