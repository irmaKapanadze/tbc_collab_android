package com.example.tbc_collab_android.domain.model.create_account

data class CreateAccountResponse(
    val token: String,
    val userId:Int,
    val email:String,
    val firstName:String,
    val lastName:String,
    val role:String,//me ar mwirdeba
    val expiresAt:String
)