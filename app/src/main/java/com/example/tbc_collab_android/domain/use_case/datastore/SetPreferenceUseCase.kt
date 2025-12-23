package com.example.tbc_collab_android.domain.use_case.datastore

import androidx.datastore.preferences.core.Preferences
import com.example.tbc_collab_android.domain.datastore.DataStoreManager
import javax.inject.Inject

class SetPreferenceUseCase @Inject constructor(
    private val preferencesRepository: DataStoreManager
){
    suspend operator fun  <T> invoke(key: Preferences.Key<T>, value: T) {
        preferencesRepository.setPreference(key, value)
    }
}