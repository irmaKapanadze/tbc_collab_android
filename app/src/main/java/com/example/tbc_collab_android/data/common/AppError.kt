package com.example.tbc_collab_android.data.common

import com.example.tbc_collab_android.domain.common.ResourceError

sealed class AppError : ResourceError {
    data class Api(val code: Int? = null) : AppError()
    object Network : AppError()
    object State : AppError()
    object Unknown : AppError()
}