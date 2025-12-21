package com.example.tbc_collab_android.data.mapper

import com.example.tbc_collab_android.data.common.AppError
import com.example.tbc_collab_android.domain.common.DomainError

fun AppError.toDomainError(): DomainError {
    return when (this) {
        AppError.Network ->
            DomainError.Network

        is AppError.Api -> when (code) {
            400 -> DomainError.Conflict
            401 -> DomainError.Unauthorized
            409 -> DomainError.Conflict
            else -> DomainError.Unknown
        }

        AppError.State,
        AppError.Unknown,
            ->
            DomainError.Unknown
    }
}