package com.example.tbc_collab_android.domain.repository

import com.example.tbc_collab_android.domain.common.DomainError
import com.example.tbc_collab_android.domain.common.Resource
import com.example.tbc_collab_android.domain.model.department.Department
import kotlinx.coroutines.flow.Flow

interface GetDepartmentsRepository {
    fun getDepartments(): Flow<Resource<List<Department>, DomainError>>
}