package com.example.tbc_collab_android.data.repository

import com.example.tbc_collab_android.data.common.HandleResponse
import com.example.tbc_collab_android.data.mapper.event.toDomain
import com.example.tbc_collab_android.data.mapper.mapResource
import com.example.tbc_collab_android.data.mapper.toDomainError
import com.example.tbc_collab_android.data.service.GetDepartmentsService
import com.example.tbc_collab_android.domain.common.DomainError
import com.example.tbc_collab_android.domain.common.Resource
import com.example.tbc_collab_android.domain.common.Resource.Error
import com.example.tbc_collab_android.domain.common.Resource.Loading
import com.example.tbc_collab_android.domain.common.Resource.Success
import com.example.tbc_collab_android.domain.model.department.Department
import com.example.tbc_collab_android.domain.repository.GetDepartmentsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
/*
class GetDepartmentsRepositoryImpl(
    private val getDepartmentsService: GetDepartmentsService,
    private val handleResponse: HandleResponse,
) : GetDepartmentsRepository {
    override fun getDepartments(): Flow<Resource<List<Department>, DomainError>> {
        return handleResponse.safeApiCall {
            getDepartmentsService.getDepartments()
        }.mapResource { dtoList ->
            dtoList.map { it.toDomain() }
        }.map { resource ->
            when (resource) {
                is Success -> Success(resource.data)
                is Resource.Error -> Error(resource.error.toDomainError())
                is Loading -> Loading
            }
        }
    }
}*/
