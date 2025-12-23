package com.example.tbc_collab_android.di.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.dataStoreFile
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import com.example.tbc_collab_android.data.datastore.DataStoreManagerImpl
import com.example.tbc_collab_android.domain.datastore.DataStoreManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataStoreModule {

    @Provides
    @Singleton
    fun provideDataStore(
        @ApplicationContext context: Context,
    ): DataStore<Preferences> =
        PreferenceDataStoreFactory.create(
            produceFile = {
                context.filesDir.resolve("datastore/app.preferences_pb")
            }
        )

    @Provides
    @Singleton
    fun provideDataStoreManager(
        dataStore: DataStore<Preferences>,
    ): DataStoreManager =
        DataStoreManagerImpl(dataStore)
}