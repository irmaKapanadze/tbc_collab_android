package com.example.tbc_collab_android.presentation.screen.create_account.model

data class CreateAccountResponseUi(
    val token: String,
    val userId:Int,
    val email:String,
    val firstName:String,
    val lastName:String,
    val role:String,//me ar mwirdeba
    val expiresAt:String
)