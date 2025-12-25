package com.example.tbc_collab_android.data.remote.model.event

data class ActivityDto(
    val id:Int,
    val eventId:Int?,
    val title:String?,
    val description:String?,
    val startTime:String?,
    val durationMinutes:Int?,
    val location:String?
)