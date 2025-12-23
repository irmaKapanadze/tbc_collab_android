package com.example.tbc_collab_android.domain.repository

import com.example.tbc_collab_android.domain.common.DomainError
import com.example.tbc_collab_android.domain.common.Resource
import com.example.tbc_collab_android.domain.model.user.User
import kotlinx.coroutines.flow.Flow

interface GetMeRepository {
    fun getMe(): Flow<Resource<User, DomainError>>
}