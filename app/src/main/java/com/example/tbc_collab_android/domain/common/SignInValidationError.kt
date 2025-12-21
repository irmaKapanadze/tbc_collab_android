package com.example.tbc_collab_android.domain.common

enum class SignInValidationError : ResourceError {
    EMAIL_EMPTY,
    PASSWORD_EMPTY,
    EMAIL_WRONG_FORMAT,
    UNKNOWN,
}