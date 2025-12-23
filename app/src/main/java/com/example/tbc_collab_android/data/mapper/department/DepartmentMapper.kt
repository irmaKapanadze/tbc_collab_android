package com.example.tbc_collab_android.data.mapper.department

import com.example.tbc_collab_android.data.model.department.DepartmentDto
import com.example.tbc_collab_android.domain.model.department.Department

fun DepartmentDto.toDomain(): Department {
    return Department(
        id = id,
        department = department
    )
}