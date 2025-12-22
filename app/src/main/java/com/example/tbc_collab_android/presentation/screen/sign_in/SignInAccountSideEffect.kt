package com.example.tbc_collab_android.presentation.screen.sign_in

import com.example.tbc_collab_android.presentation.common.GenericString

sealed interface SignInAccountSideEffect{
    object NavigateToCreateAccount : SignInAccountSideEffect
    object NavigateToForgotPassword : SignInAccountSideEffect
    object NavigateToHome : SignInAccountSideEffect //aq sheidzleba daematos rame?...
    data class ShowError(val message: GenericString) : SignInAccountSideEffect
}