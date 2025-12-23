package com.example.tbc_collab_android.domain.use_case.me

import com.example.tbc_collab_android.domain.repository.GetMeRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import com.example.tbc_collab_android.domain.common.DomainError
import com.example.tbc_collab_android.domain.common.Resource
import com.example.tbc_collab_android.domain.model.user.User

class GetMeUseCase @Inject constructor(private val repository: GetMeRepository) {
    operator fun invoke(): Flow<Resource<User, DomainError>> {
        return repository.getMe()
    }
}