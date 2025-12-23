package com.example.tbc_collab_android.presentation.screen.sign_in

sealed interface SignInAccountEvent {
    data class OnSignInAccountClick(val email: String, val password: String,val rememberMe:Boolean) : SignInAccountEvent
    object OnSignUpClick : SignInAccountEvent
    object OnForgotPasswordClick : SignInAccountEvent
}