package com.example.tbc_collab_android.data.repository.sign_in

import com.example.tbc_collab_android.data.common.HandleResponse
import com.example.tbc_collab_android.data.mapper.toDomain
import com.example.tbc_collab_android.data.mapper.toDto
import com.example.tbc_collab_android.data.remote.mapper.mapResource
import com.example.tbc_collab_android.data.remote.mapper.toDomainError
import com.example.tbc_collab_android.data.remote.service.log_in.SignInAccountService
import com.example.tbc_collab_android.domain.common.DomainError
import com.example.tbc_collab_android.domain.common.Resource
import com.example.tbc_collab_android.domain.datastore.DataStoreManager
import com.example.tbc_collab_android.domain.model.sign_in_account.SignInAccountRequest
import com.example.tbc_collab_android.domain.model.sign_in_account.SignInAccountResponse
import com.example.tbc_collab_android.domain.repository.SignInAccountRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import com.example.tbc_collab_android.domain.datastore.PreferenceKeys
import kotlinx.coroutines.flow.onEach

class SignInAccountRepositoryImpl @Inject constructor(
    private val signInAccountService: SignInAccountService,
    private val handleResponse: HandleResponse,
    private val dataStoreManager: DataStoreManager
): SignInAccountRepository {
    override fun login(
        loginRequest: SignInAccountRequest
    ): Flow<Resource<SignInAccountResponse, DomainError>> {

        return handleResponse.safeApiCall {
            signInAccountService.login(loginRequest.toDto())
        }
            .mapResource { it.toDomain() }
            .onEach { resource ->
                if (resource is Resource.Success) {
                    dataStoreManager.setPreference(
                        PreferenceKeys.ACCESS_TOKEN,
                        resource.data.token
                    )
                }
            }
            .map { resource ->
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