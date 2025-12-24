package com.example.tbc_collab_android.data.repository.verify_code

import com.example.tbc_collab_android.data.common.HandleResponse
import com.example.tbc_collab_android.data.remote.mapper.toDomainError
import com.example.tbc_collab_android.data.remote.model.verify_phone.VerifyPhoneRequestDto
import com.example.tbc_collab_android.data.remote.service.verify_code.VerifyCodeService
import com.example.tbc_collab_android.domain.common.DomainError
import com.example.tbc_collab_android.domain.common.Resource
import com.example.tbc_collab_android.domain.repository.VerifyCodeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class VerifyPhoneCodeRepositoryImpl @Inject constructor(
    private val service: VerifyCodeService,
    private val handleResponse: HandleResponse,
) : VerifyCodeRepository {
    override fun verifyCode(
        phoneNumber: String,
        code: String,
    ): Flow<Resource<Unit, DomainError>> {
        return handleResponse
            .safeApiCall {
                service.verifyPhoneNumber(
                    VerifyPhoneRequestDto(
                        phoneNumber = phoneNumber,
                        code = code
                    )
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