package com.example.tbc_collab_android.data.remote.mapper.send_phone_number

import com.example.tbc_collab_android.data.remote.model.send_phone_number.SendPhoneNumberRequestDto
import com.example.tbc_collab_android.domain.model.send_phone_number.SendPhoneNumberRequest


fun SendPhoneNumberRequest.toDto(): SendPhoneNumberRequestDto {
    return SendPhoneNumberRequestDto(phoneNumber)
}
