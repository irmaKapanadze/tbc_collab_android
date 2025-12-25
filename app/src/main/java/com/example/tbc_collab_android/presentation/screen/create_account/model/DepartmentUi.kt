package com.example.tbc_collab_android.presentation.screen.create_account.model

data class DepartmentUi (
    val id:Int,
    val name:String
){
    override fun toString(): String = name
}
