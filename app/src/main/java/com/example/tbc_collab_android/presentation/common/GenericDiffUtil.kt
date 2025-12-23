package com.example.tbc_collab_android.presentation.common

import androidx.recyclerview.widget.DiffUtil

class GenericDiffUtil<T : Any>(
    private val areItemsTheSameFn: (T, T) -> Boolean,
    private val areContentsTheSameFn: (T, T) -> Boolean = { old, new -> old == new },
) : DiffUtil.ItemCallback<T>() {

    override fun areItemsTheSame(oldItem: T, newItem: T): Boolean {
        return areItemsTheSameFn(oldItem, newItem)
    }

    override fun areContentsTheSame(oldItem: T, newItem: T): Boolean {
        return areContentsTheSameFn(oldItem, newItem)
    }
}


