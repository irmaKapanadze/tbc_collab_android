package com.example.tbc_collab_android.domain.model.event

data class Event(
    val eventId:Int,
    val title:String,
    val description:String,
    val eventTypeName:String,
    val startDateTime:String,
    val endDateTime:String,
    val location:Location,
    val activities:List<Activity>,
    val speakers:List<Speaker>,
    val capacitySettings:List<CapacitySetting>,
    val confirmedCount:Int,
    val myStatus:String,
    val myPosition:Int
)