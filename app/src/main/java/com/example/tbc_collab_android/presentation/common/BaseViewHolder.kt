package com.example.tbc_collab_android.presentation.common

import android.view.View
import androidx.recyclerview.widget.RecyclerView

abstract class BaseViewHolder<T>(
    itemView: View,
) : RecyclerView.ViewHolder(itemView) {
    abstract fun bind()
}
