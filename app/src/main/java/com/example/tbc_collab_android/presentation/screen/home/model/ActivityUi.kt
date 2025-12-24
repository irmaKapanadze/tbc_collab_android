package com.example.tbc_collab_android.presentation.screen.home.model

data class ActivityUi(
    val id:Int,
    val eventId:Int,
    val title:String,
    val description:String,
    val startTime:String,
    val durationMinutes:Int,
    val location:String
)
