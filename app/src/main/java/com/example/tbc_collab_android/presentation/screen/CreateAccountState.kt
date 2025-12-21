package com.example.tbc_collab_android.presentation.screen

import com.example.tbc_collab_android.presentation.common.GenericString

data class CreateAccountState(
    val isLoading: Boolean = false,
    val error: GenericString? = null,
)