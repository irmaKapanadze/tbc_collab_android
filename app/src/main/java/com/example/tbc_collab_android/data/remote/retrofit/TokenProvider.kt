package com.example.tbc_collab_android.data.remote.retrofit

import com.example.tbc_collab_android.domain.datastore.DataStoreManager
import com.example.tbc_collab_android.domain.datastore.PreferenceKeys
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import javax.inject.Inject

class TokenProvider @Inject constructor(
    private val dataStoreManager: DataStoreManager,
) {

    fun getToken(): String? = runBlocking {
        dataStoreManager
            .getPreference(PreferenceKeys.ACCESS_TOKEN, "")
            .first()
            .takeIf { it.isNotBlank() }
    }
}
