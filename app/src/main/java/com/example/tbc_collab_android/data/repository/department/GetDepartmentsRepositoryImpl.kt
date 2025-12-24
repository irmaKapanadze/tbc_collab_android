package com.example.tbc_collab_android.data.repository.department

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
