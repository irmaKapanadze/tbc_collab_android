package com.example.tbc_collab_android.presentation.screen.home.model

data class CapacitySettingUi(
    val id:Int,
    val eventId:Int,
    val maxCapacity:Int,
    val minCapacity:Int,
    val isWaitlistedEnabled:Boolean,
    val waitlistCapacity:Int,
    val isAutoApprovedEnabled:Boolean
)