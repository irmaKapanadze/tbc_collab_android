package com.example.tbc_collab_android.domain.repository

import com.example.tbc_collab_android.domain.common.DomainError
import com.example.tbc_collab_android.domain.common.Resource
import com.example.tbc_collab_android.domain.model.sign_in_account.SignInAccountRequest
import com.example.tbc_collab_android.domain.model.sign_in_account.SignInAccountResponse
import kotlinx.coroutines.flow.Flow

interface SignInAccountRepository {
    fun login(loginRequest: SignInAccountRequest): Flow<Resource<SignInAccountResponse, DomainError>>
}