package com.example.tbc_collab_android.data.remote.mapper

import com.example.tbc_collab_android.data.common.AppError
import com.example.tbc_collab_android.domain.common.DomainError

fun AppError.toDomainError(): DomainError {
    return when (this) {
        AppError.Network ->
            DomainError.Network

        is AppError.Api -> when (code) {
            400 -> DomainError.Validation
            401 -> DomainError.Unauthorized
            404 -> DomainError.NotFound
            409 -> DomainError.Conflict
            in 500..599 -> DomainError.Server
            else -> DomainError.Unknown
        }

        AppError.State,
        AppError.Unknown,
            ->
            DomainError.Unknown
    }
}