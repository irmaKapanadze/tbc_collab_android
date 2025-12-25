package com.example.tbc_collab_android.presentation.screen.home.model

data class TrendingEventUi(
    val id:Int,
    val title:String,
    val startDateTime:String?,
    val imageUrl:String?=null,
)