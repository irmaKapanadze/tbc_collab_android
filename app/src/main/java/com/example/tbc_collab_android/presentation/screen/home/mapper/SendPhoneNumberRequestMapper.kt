package com.example.tbc_collab_android.presentation.screen.home.mapper

import com.example.tbc_collab_android.domain.model.send_phone_number.SendPhoneNumberRequest
import com.example.tbc_collab_android.presentation.screen.home.model.SendPhoneRequestUi

fun SendPhoneRequestUi.toDomain(): SendPhoneNumberRequest {
    return SendPhoneNumberRequest(
        phoneNumber = phoneNum
    )
}
