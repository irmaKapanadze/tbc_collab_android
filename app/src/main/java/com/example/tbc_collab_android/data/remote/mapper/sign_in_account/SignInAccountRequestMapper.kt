package com.example.tbc_collab_android.data.mapper

import com.example.tbc_collab_android.data.remote.model.sign_in_account.SignInAccountRequestDto
import com.example.tbc_collab_android.domain.model.sign_in_account.SignInAccountRequest

fun SignInAccountRequest.toDto(): SignInAccountRequestDto {
    return SignInAccountRequestDto(
        email = email,
        password = password
    )
}