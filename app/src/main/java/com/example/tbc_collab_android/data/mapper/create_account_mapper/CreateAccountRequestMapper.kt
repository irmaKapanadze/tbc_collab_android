package com.example.tbc_collab_android.data.mapper

import com.example.tbc_collab_android.data.model.create_account_model.CreateAccountRequestDto
import com.example.tbc_collab_android.domain.model.create_account.CreateAccountRequest

fun CreateAccountRequestDto.toDomain(): CreateAccountRequest {
    return CreateAccountRequest(
       // firstName = firstName,
       // lastName = lastName,
        email = email,
      //  phoneNumber = phoneNumber,
        // department = department,
        password = password
    )
}

fun CreateAccountRequest.toDto(): CreateAccountRequestDto {
    return CreateAccountRequestDto(
       // firstName = firstName,
       // lastName = lastName,
        email = email,
       // phoneNumber = phoneNumber,
       // department = department,
        password = password
    )
}