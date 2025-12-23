package com.example.tbc_collab_android.presentation.common

import com.example.tbc_collab_android.R
import com.example.tbc_collab_android.domain.common.DomainError
import com.example.tbc_collab_android.domain.common.ResourceError
import com.example.tbc_collab_android.domain.common.SignInValidationError
import com.example.tbc_collab_android.presentation.common.GenericString.*

fun ResourceError.toGenericString(): GenericString {
    return when (this) {
        is SignInValidationError -> when (this) {

            SignInValidationError.EMAIL_WRONG_FORMAT ->
                StringResource(R.string.wrong_email_format)
            SignInValidationError.UNKNOWN -> StringResource(R.string.unknown_error)
            SignInValidationError.PASSWORD1_NOT_EQUAL_PASSWORD2 -> StringResource(R.string.password1_not_equal_password2)
            SignInValidationError.PHONE_NUMBER_NOT_CHECKED -> StringResource(R.string.phone_number_not_checked)
            SignInValidationError.EMPTY_FIELDS -> StringResource(R.string.fil_all_the_fields)
        }

        is DomainError -> when (this) {
            DomainError.Network ->
                StringResource(R.string.network_error)
            DomainError.Unauthorized ->
                StringResource(R.string.unauthorized)
            DomainError.Conflict ->
                StringResource(R.string.conflict)
            DomainError.Unknown ->
                StringResource(R.string.unknown_error)
            DomainError.NotFound -> TODO()
            DomainError.Server -> TODO()
            DomainError.Validation -> TODO()
        }
        else -> GenericString.StringResource(R.string.unknown_error)
    }
}