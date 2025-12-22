package com.example.tbc_collab_android.data.mapper

import com.example.tbc_collab_android.data.model.sign_in_account_model.SignInAccountResponseDto
import com.example.tbc_collab_android.domain.model.sign_in_account.SignInAccountResponse

fun SignInAccountResponseDto.toDomain(): SignInAccountResponse {
    return SignInAccountResponse(
        token = token
    )
}