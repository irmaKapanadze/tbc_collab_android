package com.example.tbc_collab_android.di.service

import com.example.tbc_collab_android.BuildConfig
import com.example.tbc_collab_android.data.remote.interceptor.AuthInterceptor
import com.example.tbc_collab_android.data.remote.service.sign_in.CreateAccountService
import com.example.tbc_collab_android.data.remote.service.log_in.SignInAccountService
import com.example.tbc_collab_android.data.remote.service.me.GetMeService
import com.example.tbc_collab_android.data.remote.service.department.GetDepartmentsService
import com.example.tbc_collab_android.data.remote.service.send_phone_number.SendPhoneNumberService
import com.example.tbc_collab_android.data.remote.service.trending_event.GetTrendingEventsService
import com.example.tbc_collab_android.data.remote.service.verify_code.VerifyCodeService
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
                HttpLoggingInterceptor.Level.HEADERS
            } else {
                HttpLoggingInterceptor.Level.NONE
            }
        }

    @Provides
    @Singleton
    fun provideOkHttpClient(
        authInterceptor: AuthInterceptor,
        loggingInterceptor: HttpLoggingInterceptor
    ): OkHttpClient =
        OkHttpClient.Builder()
            .addInterceptor(authInterceptor)
            .addInterceptor(loggingInterceptor)
            .build()

    @Provides
    @Singleton
    fun provideRetrofit(
        okHttpClient: OkHttpClient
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
    fun provideGetDepartments(retrofit: Retrofit): GetDepartmentsService {
        return retrofit.create(GetDepartmentsService::class.java)
    }
   @Provides
   @Singleton
   fun provideGetMe(retrofit: Retrofit): GetMeService {
       return retrofit.create(GetMeService ::class.java)
   }


    @Provides
    @Singleton
    fun provideGetTrendingEvents(retrofit: Retrofit): GetTrendingEventsService {
        return retrofit.create(GetTrendingEventsService ::class.java)
    }

    @Provides
    @Singleton
    fun provideSendPhoneNumber(retrofit: Retrofit): SendPhoneNumberService {
        return retrofit.create(SendPhoneNumberService::class.java)
    }

    @Provides
    @Singleton
    fun provideVerifyCode(retrofit: Retrofit): VerifyCodeService {
        return retrofit.create(VerifyCodeService::class.java)
    }

}