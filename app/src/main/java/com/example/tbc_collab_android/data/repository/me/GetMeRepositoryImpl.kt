package com.example.tbc_collab_android.data.repository.me

import com.example.tbc_collab_android.data.common.HandleResponse
import com.example.tbc_collab_android.data.remote.mapper.mapResource
import com.example.tbc_collab_android.data.remote.mapper.toDomainError
import com.example.tbc_collab_android.data.remote.mapper.user.toDomain
import com.example.tbc_collab_android.data.remote.service.me.GetMeService
import com.example.tbc_collab_android.domain.common.DomainError
import com.example.tbc_collab_android.domain.common.Resource
import com.example.tbc_collab_android.domain.model.user.User
import com.example.tbc_collab_android.domain.repository.GetMeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetMeRepositoryImpl @Inject constructor(
    private val getMeService: GetMeService,
    private val handleResponse: HandleResponse,
) : GetMeRepository {
    override fun getMe(): Flow<Resource<User, DomainError>> {
        return handleResponse.safeApiCall {
            getMeService.getMe()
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