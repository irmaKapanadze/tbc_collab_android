package com.example.tbc_collab_android.presentation.screen

sealed interface CreateAccountEvent {
    data class OnSendOtpClick(val number:String) : CreateAccountEvent
    data class OnCreateAccountClick(val email:String,val password:String): CreateAccountEvent
    object OnSignInClick : CreateAccountEvent
}