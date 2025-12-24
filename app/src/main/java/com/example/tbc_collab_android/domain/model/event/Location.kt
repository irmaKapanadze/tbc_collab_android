package com.example.tbc_collab_android.domain.model.event

data class Location(
    val id: Int,
    val type: Int,
    val venueName: String,
    val address: String,
    val city: String,
    val room: String,
    val floor: String
)