package com.example.tbc_collab_android.presentation.common

import android.content.Context
import androidx.annotation.StringRes

sealed interface GenericString {
    data class DynamicString(val value: String) : GenericString
    data class StringResource(@StringRes val id: Int) : GenericString

    fun getString(context: Context): String {
        return when (this) {
            is DynamicString -> value
            is StringResource -> context.getString(id)
        }
    }
}