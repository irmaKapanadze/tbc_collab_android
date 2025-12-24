package com.example.tbc_collab_android.data.remote.mapper.user

import com.example.tbc_collab_android.data.remote.model.user.UserDto
import com.example.tbc_collab_android.domain.model.user.User

fun UserDto.toDomain(): User {
    return User(
        id = id,
        email = email,
        firstName = firstName,
        lastName = lastName,
        phoneNumber = phoneNumber,
        department = department,
        isPhoneVerified = isPhoneVerified,
        role = role
    )
}