package com.example.tbc_collab_android.presentation.screen.home.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import com.example.tbc_collab_android.databinding.EventCardLayoutBinding
import com.example.tbc_collab_android.presentation.common.BaseAdapter
import com.example.tbc_collab_android.presentation.common.BaseViewHolder
import com.example.tbc_collab_android.presentation.common.GenericDiffUtil
import com.example.tbc_collab_android.presentation.screen.home.model.UpcomingEvent

class UpcomingEventsAdapter :
    BaseAdapter<UpcomingEvent, UpcomingEventsAdapter.UpcomingEventsViewHolder>(
        diffCallback = GenericDiffUtil(
        areItemsTheSameFn = { old, new -> old.eventId == new.eventId }
    )) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int,
    ): UpcomingEventsViewHolder {
        val binding = EventCardLayoutBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return UpcomingEventsViewHolder(binding)
    }

    inner class UpcomingEventsViewHolder(private val binding: EventCardLayoutBinding) :
        BaseViewHolder<UpcomingEvent>(binding.root) {
        override fun bind() {
            val event = getItem(adapterPosition)
            binding.apply {
                month.text = event.startDateTime.toString()
                day.text = event.startDateTime.toString()
                title.text = event.title
                timeBorders.text =
                    event.startDateTime.toString() + "-" + event.endDateTime.toString()
                location.text = event.location.venueName
                eventDescription.text = event.description
                peopleAttending.text = event.confirmedCount.toString()
                viewDetails.text = event.myStatus
            }
        }
    }

}