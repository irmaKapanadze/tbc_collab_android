package com.example.tbc_collab_android.data.mapper

import com.example.tbc_collab_android.data.model.CreateAccountResponseDto
import com.example.tbc_collab_android.domain.model.CreateAccountResponse

fun CreateAccountResponseDto.toDomain(): CreateAccountResponse {
    return CreateAccountResponse(
        token = token
    )
}