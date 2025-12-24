package com.example.tbc_collab_android.data.remote.model.create_account

data class CreateAccountRequestDto(
    val email: String,
    val password: String,
    val firstName:String,
    val lastName:String,
    val phoneNumber:String,
    val department:String
)
