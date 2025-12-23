package com.example.tbc_collab_android.domain.model.create_account

data class CreateAccountRequest(
    val email: String,
    val password: String,
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val department: String,
    val password2:String?=null,
    val agreeToTerms:Boolean?=null,
    val isDepartmentSelected:Boolean?=null,
    val isPhoneNumberChecked:Boolean?=null

)