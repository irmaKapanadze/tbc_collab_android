package com.example.tbc_collab_android.data.datastore

interface TokenProvider {
    fun getToken(): String?
}