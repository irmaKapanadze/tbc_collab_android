package com.example.tbc_collab_android.presentation.screen.create_account

import com.example.tbc_collab_android.presentation.screen.create_account.model.DepartmentUi

data class CreateAccountState(
    val isLoading: Boolean = false,
    val otpCode: String = "",
    val isOtpSent: Boolean = false,
    val departments: List<DepartmentUi> = emptyList(),
    val selectedDepartment: DepartmentUi? = null
)
