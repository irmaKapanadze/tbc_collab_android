package com.example.tbc_collab_android.presentation.screen.home.mapper

import android.util.Log
import com.example.tbc_collab_android.domain.model.trending_event.TrendingEvent
import com.example.tbc_collab_android.presentation.screen.home.model.TrendingEventUi

fun TrendingEvent.toPresentation(): TrendingEventUi{
    return TrendingEventUi(
        id = id,
        title = title,
        startDateTime = startDateTime,
        imageUrl = imageUrl
    )
}