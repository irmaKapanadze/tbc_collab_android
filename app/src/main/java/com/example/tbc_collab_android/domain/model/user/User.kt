package com.example.tbc_collab_android.domain.model.user

data class User(
    val id: Int,
    val email: String,
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val department: String?,
    val isPhoneVerified: Boolean,
    val role: String
)