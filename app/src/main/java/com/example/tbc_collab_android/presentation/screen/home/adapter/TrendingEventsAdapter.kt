package com.example.tbc_collab_android.presentation.screen.home.adapter

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.tbc_collab_android.R
import com.example.tbc_collab_android.databinding.TrendingEventItemBinding
import com.example.tbc_collab_android.presentation.screen.home.model.TrendingEventUi

class TrendingEventsAdapter :
    ListAdapter<TrendingEventUi, TrendingEventsAdapter.TrendingEventViewHolder>(
        TrendingEventDiffCallback
    ) {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TrendingEventViewHolder {
        val binding = TrendingEventItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        Log.d("HOME_ADAPTER", "onCreateViewHolder")
        return TrendingEventViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TrendingEventViewHolder, position: Int) {
        Log.d("HOME_ADAPTER", "onBindViewHolder position=$position")
        holder.bind(getItem(position))
    }

    class TrendingEventViewHolder(
        private val binding: TrendingEventItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: TrendingEventUi) = with(binding) {
            title.text = item.title
            date.text = item.startDateTime
            trendingEventPhoto.load(item.imageUrl){
                placeholder(R.drawable.ic_launcher_background)
                error(R.drawable.ic_launcher_background)
            }
        }
    }

    companion object {
        val TrendingEventDiffCallback = object : DiffUtil.ItemCallback<TrendingEventUi>() {

            override fun areItemsTheSame(
                oldItem: TrendingEventUi,
                newItem: TrendingEventUi
            ): Boolean {
                return oldItem.title == newItem.title
            }

            override fun areContentsTheSame(
                oldItem: TrendingEventUi,
                newItem: TrendingEventUi
            ): Boolean {
                return oldItem == newItem
            }
        }
    }
}
