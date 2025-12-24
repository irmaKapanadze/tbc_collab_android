package com.example.tbc_collab_android.data.remote.model.event

data class LocationDto(
    val id: Int,
    val type: Int,
    val venueName: String,
    val address: String,
    val city: String,
    val room: String,
    val floor: String
)