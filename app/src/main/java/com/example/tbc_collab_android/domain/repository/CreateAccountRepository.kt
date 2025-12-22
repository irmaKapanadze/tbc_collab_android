package com.example.tbc_collab_android.domain.repository

import com.example.tbc_collab_android.domain.common.DomainError
import com.example.tbc_collab_android.domain.common.Resource
import com.example.tbc_collab_android.domain.model.create_account.CreateAccountRequest
import com.example.tbc_collab_android.domain.model.create_account.CreateAccountResponse
import kotlinx.coroutines.flow.Flow
interface CreateAccountRepository {
    fun register(registerRequest: CreateAccountRequest): Flow<Resource<CreateAccountResponse, DomainError>>
}