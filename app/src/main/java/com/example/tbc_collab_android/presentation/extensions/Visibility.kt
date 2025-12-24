package com.example.tbc_collab_android.presentation.extensions

import android.view.View

fun View.setVisible(condition: Boolean) {
    visibility = if (condition) View.VISIBLE else View.GONE
}