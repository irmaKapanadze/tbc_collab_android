package com.example.tbc_collab_android.presentation.screen.home.mapper

import com.example.tbc_collab_android.domain.model.event.CapacitySetting
import com.example.tbc_collab_android.presentation.screen.home.model.CapacitySettingUi

fun CapacitySetting.toPresentation(): CapacitySettingUi{
    return CapacitySettingUi(
        id = this.id,
        eventId = this.eventId,
        maxCapacity = this.maxCapacity,
        minCapacity = this.minCapacity,
        isWaitlistedEnabled = this.isWaitlistedEnabled,
        waitlistCapacity = this.waitlistCapacity,
        isAutoApprovedEnabled = this.isAutoApprovedEnabled
    )

}