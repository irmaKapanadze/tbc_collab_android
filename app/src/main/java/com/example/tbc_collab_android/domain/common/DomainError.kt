package com.example.tbc_collab_android.domain.common

sealed interface DomainError:ResourceError{
    data object Network : DomainError
    data object Validation:DomainError
    data object NotFound : DomainError
    data object Server : DomainError
    data object Unauthorized : DomainError
    data object Conflict : DomainError
    data object Unknown : DomainError
}
