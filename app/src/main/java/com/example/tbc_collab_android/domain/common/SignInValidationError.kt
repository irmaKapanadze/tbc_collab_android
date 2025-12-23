package com.example.tbc_collab_android.domain.common

enum class SignInValidationError : ResourceError {
    PASSWORD1_NOT_EQUAL_PASSWORD2,
    PHONE_NUMBER_NOT_CHECKED,
    EMPTY_FIELDS,
    EMAIL_WRONG_FORMAT,
    UNKNOWN
}