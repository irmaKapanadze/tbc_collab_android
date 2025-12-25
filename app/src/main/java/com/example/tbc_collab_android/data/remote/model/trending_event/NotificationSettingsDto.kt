package com.example.tbc_collab_android.data.remote.model.trending_event

data class NotificationSettingsDto(
    val eventId: Int?,
    val isRegistrationConfirmation: Boolean?,
    val is24HourReminder: Boolean?,
    val is1HourReminder: Boolean?,
    val isWaitListUpdateNotified: Boolean?,
    val isEventUpdateNotified: Boolean?
)
