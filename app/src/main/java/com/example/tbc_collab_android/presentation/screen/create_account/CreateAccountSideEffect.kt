package com.example.tbc_collab_android.presentation.screen.create_account

import com.example.tbc_collab_android.presentation.common.GenericString

sealed interface CreateAccountSideEffect {
    object NavigateToSignIn : CreateAccountSideEffect
    data class ShowError(val message: GenericString) : CreateAccountSideEffect
}