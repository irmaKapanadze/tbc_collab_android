package com.example.tbc_collab_android.data.remote.model.trending_event

import com.example.tbc_collab_android.data.remote.model.event.CapacitySettingDto
import com.example.tbc_collab_android.data.remote.model.event.LocationDto

data class TrendingEventDto(
    val id: Int,
    val title: String,
    val categoryId: Int?,
    val categoryName: String?,
    val categoryImageUrl: String?,
    val startDateTime: String,
    val location: LocationDto?,
    val capacitySettings: CapacitySettingDto?,
    val notificationSettings: NotificationSettingsDto?,
    val confirmedCount: Int?,
    val isFull: Boolean?,
    val imageUrl: String?,
    val tags:List<String>,
    val myRegistrationStatus: String?
)

