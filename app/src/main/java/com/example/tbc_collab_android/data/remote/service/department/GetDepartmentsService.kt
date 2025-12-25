package com.example.tbc_collab_android.data.remote.service.department

import com.example.tbc_collab_android.data.remote.model.department.DepartmentDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface GetDepartmentsService {
    @GET("departments")
    suspend fun getDepartments(@Query("onlyActive") onlyActive: Boolean = true): Response<List<DepartmentDto>>
}