package com.example.tbc_collab_android.data.remote.model.verify_phone

data class VerifyPhoneRequestDto(
    val phoneNumber:String,
    val code:String
)