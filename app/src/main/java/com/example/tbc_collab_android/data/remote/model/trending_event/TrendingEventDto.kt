package com.example.tbc_collab_android.data.remote.model.trending_event

import com.example.tbc_collab_android.data.remote.model.event.CapacitySettingDto
import com.example.tbc_collab_android.data.remote.model.event.LocationDto

data class TrendingEventDto(
    val eventId: Int,
    val title: String,
    val categoryId: String,
    val categoryName: String,
    val startDateTime: String,
    val location: LocationDto,
    val capacitySettings: CapacitySettingDto,
    val notificationSettings:NotificationSettingsDto,
    val confirmedCount: Int,
    val isFull: Int,
    val imageUrl: String,
    val tag: List<String>,
    val myRegistrationStatus: String,
)