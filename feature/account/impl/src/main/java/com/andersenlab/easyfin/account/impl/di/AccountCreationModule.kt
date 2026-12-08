package com.andersenlab.easyfin.account.impl.di

import com.andersenlab.easyfin.account.impl.data.repository.AccountFilterSessionRepositoryImpl
import com.andersenlab.easyfin.account.impl.data.repository.CreateAccountSessionRepositoryImpl
import com.andersenlab.easyfin.account.impl.domain.repository.AccountFilterSessionRepository
import com.andersenlab.easyfin.account.impl.domain.repository.CreateAccountSessionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal interface AccountCreationModule {

    @Binds
    @Singleton
    fun bindCreateAccountSessionRepository(
        impl: CreateAccountSessionRepositoryImpl
    ): CreateAccountSessionRepository
}

@Module
@InstallIn(SingletonComponent::class)
internal interface AccountFilterModule {

    @Binds
    @Singleton
    fun bindAccountFilterSessionRepository(
        impl: AccountFilterSessionRepositoryImpl
    ): AccountFilterSessionRepository
}
