package com.example.tbc_collab_android.domain.use_case.send_phone_number

import com.example.tbc_collab_android.domain.repository.SendPhoneNumberRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import com.example.tbc_collab_android.domain.common.Resource
import com.example.tbc_collab_android.domain.common.DomainError

class SendPhoneNumberUseCase @Inject constructor(
    private val sendPhoneNumberRepository: SendPhoneNumberRepository
) {
    operator fun invoke(phoneNumber:String): Flow<Resource<Unit, DomainError>> {
        return sendPhoneNumberRepository.sendPhoneNumber(phoneNumber)
    }
}

