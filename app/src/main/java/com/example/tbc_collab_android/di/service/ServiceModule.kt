package com.example.tbc_collab_android.di.service

import com.example.tbc_collab_android.BuildConfig
import com.example.tbc_collab_android.data.service.CreateAccountService
import com.example.tbc_collab_android.data.service.GetDepartmentsService
import com.example.tbc_collab_android.data.service.GetEventsService
import com.example.tbc_collab_android.data.service.SignInAccountService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ServiceModule {
    @Provides
    @Singleton
    fun provideLoggingInterceptor(): HttpLoggingInterceptor =
        HttpLoggingInterceptor().apply {
            level = if (BuildConfig.DEBUG) {
                HttpLoggingInterceptor.Level.BODY
            } else {
                HttpLoggingInterceptor.Level.NONE
            }
        }

    //tu sawiro gaxdeba unda davamatot timeout-ebi/headerebi zemot
    @Provides
    @Singleton
    fun provideOkHttpClient(
        loggingInterceptor: HttpLoggingInterceptor,
    ): OkHttpClient = OkHttpClient.Builder().addInterceptor(loggingInterceptor).build()

    @Provides
    @Singleton
    fun provideRetrofit(
        okHttpClient: OkHttpClient,
    ): Retrofit =
        Retrofit.Builder()
            .baseUrl(BuildConfig.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides
    @Singleton
    fun provideCreateAccount(retrofit: Retrofit): CreateAccountService {
        return retrofit.create(CreateAccountService::class.java)
    }
    @Provides
    @Singleton
    fun provideSignInAccount(retrofit: Retrofit): SignInAccountService {
        return retrofit.create(SignInAccountService::class.java)
    }
    @Provides
    @Singleton
    fun provideGetEvents(retrofit: Retrofit): GetEventsService {
        return retrofit.create(GetEventsService::class.java)
    }
   /* @Provides
    @Singleton
    fun provideGetDepartments(retrofit: Retrofit): GetDepartmentsService {
        return retrofit.create(GetDepartmentsService::class.java)
    }*/
}