package com.example.tbc_collab_android.di.repository

import com.example.tbc_collab_android.data.repository.create_account.CreateAccountRepositoryImpl
import com.example.tbc_collab_android.data.repository.department.GetDepartmentsRepositoryImpl
import com.example.tbc_collab_android.data.repository.event.GetEventsRepositoryImpl
import com.example.tbc_collab_android.data.repository.me.GetMeRepositoryImpl
import com.example.tbc_collab_android.data.repository.send_phone_number.SendPhoneNumberRepositoryImpl
import com.example.tbc_collab_android.data.repository.sign_in.SignInAccountRepositoryImpl
import com.example.tbc_collab_android.data.repository.trending_event.GetTrendingEventsRepositoryImpl
import com.example.tbc_collab_android.data.repository.verify_code.VerifyPhoneCodeRepositoryImpl
import com.example.tbc_collab_android.domain.repository.CreateAccountRepository
import com.example.tbc_collab_android.domain.repository.GetDepartmentsRepository
import com.example.tbc_collab_android.domain.repository.GetEventsRepository
import com.example.tbc_collab_android.domain.repository.GetMeRepository
import com.example.tbc_collab_android.domain.repository.GetTrendingEventsRepository
import com.example.tbc_collab_android.domain.repository.SendPhoneNumberRepository
import com.example.tbc_collab_android.domain.repository.SignInAccountRepository
import com.example.tbc_collab_android.domain.repository.VerifyCodeRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindCreateAccountRepository(
        createAccountRepositoryImpl: CreateAccountRepositoryImpl,
    ): CreateAccountRepository
    @Binds
    @Singleton
    abstract fun bindSignInAccountRepository(
        signInAccountRepositoryImpl: SignInAccountRepositoryImpl,
    ): SignInAccountRepository

    @Binds
    @Singleton
    abstract fun bindGetEventsRepository(
        getEventsRepositoryImpl: GetEventsRepositoryImpl,
    ): GetEventsRepository

    @Binds
    @Singleton
    abstract fun bindGetDepartmentsRepository(
        getDepartmentsRepositoryImpl: GetDepartmentsRepositoryImpl,
    ): GetDepartmentsRepository

    @Binds
    @Singleton
    abstract fun bindGetTrendingEventsRepository(
        getTrendingEventsRepositoryImpl: GetTrendingEventsRepositoryImpl,
    ): GetTrendingEventsRepository

    @Binds
    @Singleton
    abstract fun bindGetMeRepository(
        getMeRepositoryImpl: GetMeRepositoryImpl,
    ): GetMeRepository

    @Binds
    @Singleton
    abstract fun bindSendPhoneNumberRepository(
        sendPhoneNumberRepositoryImpl: SendPhoneNumberRepositoryImpl,
    ): SendPhoneNumberRepository

    @Binds
    @Singleton
    abstract fun bindVerifyCodeRepository(
        verifyCodeRepositoryImpl: VerifyPhoneCodeRepositoryImpl,
    ): VerifyCodeRepository



}