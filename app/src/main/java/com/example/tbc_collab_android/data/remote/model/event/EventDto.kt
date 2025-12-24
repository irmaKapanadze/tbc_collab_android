package com.example.tbc_collab_android.data.remote.model.event

data class EventDto(
    val eventId:Int,
    val title:String,
    val description:String,
    val eventTypeName:String,
    val startDateTime:String,
    val endDateTime:String,
    val location:LocationDto,
    val activities:List<ActivityDto>,
    val speakers:List<SpeakerDto>,
    val capacitySettings:List<CapacitySettingDto>,
    val confirmedCount:Int,
    val myStatus:String,
    val myPosition:Int
)