package com.example.tbc_collab_android.domain.common

sealed class DomainError:ResourceError{
    object Network : DomainError()
    object Unauthorized : DomainError()
    object Conflict : DomainError()
    object Unknown : DomainError()
}
