package com.example.tbc_collab_android.domain.util

private val EMAIL_REGEX =
    Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")

fun String.isValidEmail(): Boolean {
    return matches(EMAIL_REGEX)
}