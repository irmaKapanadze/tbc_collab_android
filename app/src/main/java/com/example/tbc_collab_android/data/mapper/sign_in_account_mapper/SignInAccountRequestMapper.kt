package com.example.tbc_collab_android.data.mapper

import com.example.tbc_collab_android.data.model.sign_in_account_model.SignInAccountRequestDto
import com.example.tbc_collab_android.domain.model.sign_in_account.SignInAccountRequest

fun SignInAccountRequestDto.toDomain(): SignInAccountRequest {
    return SignInAccountRequest (
        email = email,
        password = password
    )
}

fun SignInAccountRequest.toDto(): SignInAccountRequestDto {
    return SignInAccountRequestDto(
        email = email,
        password = password
    )
}