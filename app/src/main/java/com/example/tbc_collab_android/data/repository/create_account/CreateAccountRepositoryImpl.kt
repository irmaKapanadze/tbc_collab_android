package com.example.tbc_collab_android.data.repository.create_account

import com.example.tbc_collab_android.data.common.HandleResponse
import com.example.tbc_collab_android.data.mapper.toDomain
import com.example.tbc_collab_android.data.mapper.toDto
import com.example.tbc_collab_android.data.remote.mapper.mapResource
import com.example.tbc_collab_android.data.remote.mapper.toDomainError
import com.example.tbc_collab_android.data.remote.service.sign_in.CreateAccountService
import com.example.tbc_collab_android.domain.common.DomainError
import com.example.tbc_collab_android.domain.common.Resource
import com.example.tbc_collab_android.domain.model.create_account.CreateAccountRequest
import com.example.tbc_collab_android.domain.model.create_account.CreateAccountResponse
import com.example.tbc_collab_android.domain.repository.CreateAccountRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CreateAccountRepositoryImpl @Inject constructor(
    private val createAccountService: CreateAccountService,
    private val handleResponse: HandleResponse,
) : CreateAccountRepository {
    override fun register(registerRequest: CreateAccountRequest): Flow<Resource<CreateAccountResponse, DomainError>> {
        return handleResponse.safeApiCall {
            createAccountService.register(registerRequest.toDto())
        }.mapResource {
            it.toDomain()
        }.map { resource ->
            when (resource) {
                is Resource.Success ->
                    Resource.Success(resource.data)

                is Resource.Error ->
                    Resource.Error(resource.error.toDomainError())

                Resource.Loading ->
                    Resource.Loading
            }
        }
    }
}