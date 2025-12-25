package com.example.tbc_collab_android.data.repository.department

import com.example.tbc_collab_android.data.common.HandleResponse
import com.example.tbc_collab_android.data.remote.mapper.mapResource
import com.example.tbc_collab_android.data.remote.service.department.GetDepartmentsService
import com.example.tbc_collab_android.domain.common.Resource
import com.example.tbc_collab_android.domain.repository.GetDepartmentsRepository
import kotlinx.coroutines.flow.Flow
import com.example.tbc_collab_android.domain.model.department.Department
import com.example.tbc_collab_android.domain.common.DomainError
import com.example.tbc_collab_android.data.remote.mapper.department.toDomain
import com.example.tbc_collab_android.data.remote.mapper.toDomainError
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetDepartmentsRepositoryImpl@Inject constructor(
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
                is Resource.Success -> Resource.Success(resource.data)
                is Resource.Error -> Resource.Error(resource.error.toDomainError())
                is Resource.Loading -> Resource.Loading
            }
        }
    }
}
