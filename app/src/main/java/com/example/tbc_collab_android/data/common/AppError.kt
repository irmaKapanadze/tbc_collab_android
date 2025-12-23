package com.example.tbc_collab_android.data.common

import com.example.tbc_collab_android.domain.common.ResourceError

sealed interface AppError : ResourceError {
    data class Api(val code: Int? = null) : AppError
    data object Network : AppError
    data object State : AppError
    data object Unknown : AppError
}