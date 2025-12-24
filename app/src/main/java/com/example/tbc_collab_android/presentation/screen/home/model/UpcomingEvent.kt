package com.example.tbc_collab_android.presentation.screen.home.model

data class UpcomingEvent(
    val eventId:Int,
    val title:String,
    val description:String,
    val eventTypeName:String,
    val startDateTime:String,
    val endDateTime:String,
    val location: LocationUi,
    val activities:List<ActivityUi>,
    val speakers:List<SpeakerUi>,
    val capacitySettings:List<CapacitySettingUi>,
    val confirmedCount:Int,
    val myStatus:String,
    val myPosition:Int
)