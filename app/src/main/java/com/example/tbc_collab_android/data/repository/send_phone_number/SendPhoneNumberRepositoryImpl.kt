package com.example.tbc_collab_android.data.repository.send_phone_number

import com.example.tbc_collab_android.data.common.HandleResponse
import com.example.tbc_collab_android.data.remote.mapper.toDomainError
import com.example.tbc_collab_android.data.remote.service.send_phone_number.SendPhoneNumberService
import com.example.tbc_collab_android.domain.repository.SendPhoneNumberRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import com.example.tbc_collab_android.data.remote.model.send_phone_number.SendPhoneNumberRequestDto
import com.example.tbc_collab_android.domain.common.DomainError
import com.example.tbc_collab_android.domain.common.Resource
import kotlinx.coroutines.flow.map

class SendPhoneNumberRepositoryImpl @Inject constructor(
    private val sendPhoneNumberService: SendPhoneNumberService,
    private val handleResponse: HandleResponse,
) : SendPhoneNumberRepository {
    override fun sendPhoneNumber(phoneNumber: String): Flow<Resource<Unit, DomainError>> {
        return handleResponse
            .safeApiCall {
                sendPhoneNumberService.sendPhoneCode(
                    SendPhoneNumberRequestDto(phoneNumber)
                )
            }
            .map { resource ->
                when (resource) {
                    is Resource.Success ->
                        Resource.Success(Unit)

                    is Resource.Error ->
                        Resource.Error(resource.error.toDomainError())

                    Resource.Loading ->
                        Resource.Loading
                }
            }
    }
}
