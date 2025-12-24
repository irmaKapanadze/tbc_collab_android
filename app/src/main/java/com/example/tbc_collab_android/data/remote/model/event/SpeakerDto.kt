package com.example.tbc_collab_android.data.remote.model.event

data class SpeakerDto(
    val id:Int,
    val eventId:Int,
    val name:String,
    val role:String,
    val imageUrl:String
)