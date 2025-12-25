package com.example.tbc_collab_android.data.remote.model

import com.example.tbc_collab_android.data.remote.model.event.ActivityDto
import com.example.tbc_collab_android.data.remote.model.event.CapacitySettingDto
import com.example.tbc_collab_android.data.remote.model.event.LocationDto
import com.example.tbc_collab_android.data.remote.model.trending_event.NotificationSettingsDto

data class EventDto(
    val title: String,
    val description: String,
    val startTime: String,
    val endDateTime: String,
    val imageUrl: String,
    val category: String?,
    val categoryId: String?,
    val location: LocationDto?,
    val activities: List<ActivityDto>?,
    val speakers: List<SpeakersDto>,
    val capacitySettings: CapacitySettingDto?,
    val notificationSettings: NotificationSettingsDto?,
)