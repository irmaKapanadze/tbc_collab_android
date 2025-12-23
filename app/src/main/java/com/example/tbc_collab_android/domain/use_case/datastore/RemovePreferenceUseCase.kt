package com.example.tbc_collab_android.domain.use_case.datastore

import androidx.datastore.preferences.core.Preferences
import com.example.tbc_collab_android.domain.datastore.DataStoreManager
import javax.inject.Inject

class RemovePreferenceUseCase @Inject constructor(
    private val preferencesRepository: DataStoreManager
)  {
    suspend operator fun invoke(keys: List<Preferences.Key<*>>) {
        preferencesRepository.removePreferences(keys)
    }
}