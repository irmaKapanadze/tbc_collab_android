package com.example.tbc_collab_android.data.model.create_account_model

data class CreateAccountResponseDto(
    val token: String,
    val userId:Int,
    val email:String,
    val firstName:String,
    val lastName:String,
    val role:String,//me ar mwirdeba
    val expiresAt:String
)