package com.example.tbc_collab_android.domain.model.event

data class Activity(
    val id:Int,
    val eventId:Int,
    val title:String,
    val description:String,
    val startTime:String,
    val durationMinutes:Int,
    val location:String
)