package com.example.tbc_collab_android.presentation.screen.create_account

sealed interface CreateAccountEvent {
    data class OnSendOtpClick(val number:String) : CreateAccountEvent
    data class OnCreateAccountClick(val email:String,val password:String,val firstName:String,val lastName:String,val phoneNumber:String,val department:String,val password2:String,val agreeToTerms:Boolean,val isDepartmentSelected:Boolean,val isPhoneNumberChecked:Boolean) : CreateAccountEvent
    object OnSignInClick : CreateAccountEvent
}