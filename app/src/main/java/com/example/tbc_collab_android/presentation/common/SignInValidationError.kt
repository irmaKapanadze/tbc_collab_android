package com.example.tbc_collab_android.presentation.common

import com.example.tbc_collab_android.R
import com.example.tbc_collab_android.domain.common.DomainError
import com.example.tbc_collab_android.domain.common.ResourceError
import com.example.tbc_collab_android.domain.common.SignInValidationError
import com.example.tbc_collab_android.presentation.common.GenericString.*

fun ResourceError.toGenericString(): GenericString {
    return when (this) {
        is SignInValidationError -> when (this) {
            SignInValidationError.EMAIL_EMPTY ->
                StringResource(R.string.email_is_empty)

            SignInValidationError.PASSWORD_EMPTY ->
                StringResource(R.string.password_is_empty)

            SignInValidationError.EMAIL_WRONG_FORMAT ->
                StringResource(R.string.wrong_email_format)

            SignInValidationError.UNKNOWN -> StringResource(R.string.unknown_error)
        }

        is DomainError -> when (this) {
            DomainError.Network ->
                GenericString.StringResource(R.string.network_error)

            DomainError.Unauthorized ->
                GenericString.StringResource(R.string.unauthorized)

            DomainError.Conflict ->
                GenericString.StringResource(R.string.conflict)

            DomainError.Unknown ->
                GenericString.StringResource(R.string.unknown_error)
        }

        else -> GenericString.StringResource(R.string.unknown_error)
    }
}