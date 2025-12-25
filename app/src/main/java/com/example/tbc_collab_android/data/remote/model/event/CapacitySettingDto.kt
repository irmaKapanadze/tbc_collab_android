package com.example.tbc_collab_android.data.remote.model.event

data class CapacitySettingDto(
    val id: Int?,
    val eventId: Int?,
    val maxCapacity: Int?,
    val minCapacity: Int?,
    val isWaitListEnabled: Boolean?,
    val waitListCapacity: Int?,
    val isAutoApproveEnabled: Boolean?
)



