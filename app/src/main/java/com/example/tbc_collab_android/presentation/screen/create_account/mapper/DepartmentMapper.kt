package com.example.tbc_collab_android.presentation.screen.create_account.mapper

import com.example.tbc_collab_android.domain.model.department.Department
import com.example.tbc_collab_android.presentation.screen.create_account.model.DepartmentUi

fun Department.toPresentation(): DepartmentUi {
    return DepartmentUi(
        id = id,
        name = name
    )
}