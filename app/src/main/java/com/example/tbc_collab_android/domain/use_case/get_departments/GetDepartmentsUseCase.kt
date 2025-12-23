package com.example.tbc_collab_android.domain.use_case.get_departments

import com.example.tbc_collab_android.domain.common.DomainError
import com.example.tbc_collab_android.domain.common.Resource
import com.example.tbc_collab_android.domain.model.department.Department
import com.example.tbc_collab_android.domain.repository.GetDepartmentsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/*class GetDepartmentsUseCase @Inject constructor(
    private val repository: GetDepartmentsRepository
){
    operator fun invoke(): Flow<Resource<List<Department>, DomainError>> {
        return repository.getDepartments()
    }
}*/