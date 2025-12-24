package com.example.tbc_collab_android.domain.repository

import com.example.tbc_collab_android.domain.common.DomainError
import com.example.tbc_collab_android.domain.common.Resource
import kotlinx.coroutines.flow.Flow

interface VerifyCodeRepository {
    fun verifyCode(
        phoneNumber: String,
        code: String
    ): Flow<Resource<Unit, DomainError>>
}