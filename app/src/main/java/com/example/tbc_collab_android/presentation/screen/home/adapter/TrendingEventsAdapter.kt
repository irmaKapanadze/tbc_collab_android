package com.example.tbc_collab_android.presentation.screen.home.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import coil.load
import com.example.tbc_collab_android.R
import com.example.tbc_collab_android.databinding.TrendingEventItemBinding
import com.example.tbc_collab_android.presentation.common.BaseAdapter
import com.example.tbc_collab_android.presentation.common.BaseViewHolder
import com.example.tbc_collab_android.presentation.common.GenericDiffUtil
import com.example.tbc_collab_android.presentation.screen.home.model.TrendingEventUi

class TrendingEventsAdapter :
    BaseAdapter<TrendingEventUi, TrendingEventsAdapter.TrendingEventsViewHolder>(
        diffCallback = GenericDiffUtil(
            areItemsTheSameFn = { old, new -> old.eventId == new.eventId }
        )) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int,
    ): TrendingEventsViewHolder {
        val binding = TrendingEventItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TrendingEventsViewHolder(binding)
    }

    inner class TrendingEventsViewHolder(private val binding: TrendingEventItemBinding) :
        BaseViewHolder<TrendingEventUi>(binding.root) {
        override fun bind() {
            val event = getItem(adapterPosition)
            binding.apply {
                trendingEventPhoto.load(event.imageUrl) {
                    placeholder(R.drawable.ic_launcher_foreground)
                    error(R.drawable.ic_launcher_foreground)
                }
                title.text = event.title
                date.text = event.startDateTime
            }
        }
    }
}