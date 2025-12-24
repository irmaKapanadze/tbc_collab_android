package com.example.tbc_collab_android.domain.model.event

data class Speaker(
    val id:Int,
    val eventId:Int,
    val name:String,
    val role:String,
    val imageUrl:String
)