package com.example.tbc_collab_android.presentation.screen.home.mapper

import com.example.tbc_collab_android.domain.model.event.Location
import com.example.tbc_collab_android.presentation.screen.home.model.LocationUi

fun Location.toPresentation(): LocationUi{
    return LocationUi(
        id = this.id,
        type = this.type,
        venueName = this.venueName,
        address = this.address,
        city = this.city,
        room = this.room,
        floor = this.floor
    )
}