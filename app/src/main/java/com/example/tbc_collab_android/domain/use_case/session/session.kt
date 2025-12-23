package com.example.tbc_collab_android.domain.use_case.session

import androidx.datastore.preferences.core.stringPreferencesKey
import com.example.tbc_collab_android.domain.datastore.DataStoreManager
import com.example.tbc_collab_android.domain.datastore.PreferencesKeys
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class CheckUserSessionUseCase @Inject constructor(
    private val dataStoreManager: DataStoreManager
) {
    suspend operator fun invoke(): Boolean {
        val token = dataStoreManager.getPreference(
            stringPreferencesKey(PreferencesKeys.ACCESS_TOKEN),
            ""
        ).first()
        return token.isNotBlank()
    }
}