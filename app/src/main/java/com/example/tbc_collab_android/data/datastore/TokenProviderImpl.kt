package com.example.tbc_collab_android.data.datastore

import com.example.tbc_collab_android.domain.datastore.DataStoreManager
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import javax.inject.Inject
import com.example.tbc_collab_android.domain.datastore.PreferenceKeys

class TokenProviderImpl @Inject constructor(
    private val dataStoreManager: DataStoreManager
) : TokenProvider {
    override fun getToken(): String? = runBlocking {
        dataStoreManager
            .getPreference(PreferenceKeys.ACCESS_TOKEN, "")
            .first()
            .takeIf { it.isNotBlank() }
    }
}
