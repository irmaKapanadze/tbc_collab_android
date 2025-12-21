package com.example.tbc_collab_android.domain.repository

import com.example.tbc_collab_android.domain.common.DomainError
import com.example.tbc_collab_android.domain.common.Resource
import com.example.tbc_collab_android.domain.model.CreateAccountRequest
import com.example.tbc_collab_android.domain.model.CreateAccountResponse
import kotlinx.coroutines.flow.Flow
interface CreateAccountRepository {
    fun register(registerRequest: CreateAccountRequest): Flow<Resource<CreateAccountResponse, DomainError>>
}