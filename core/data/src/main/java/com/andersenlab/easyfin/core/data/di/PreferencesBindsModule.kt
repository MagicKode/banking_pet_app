package com.andersenlab.easyfin.core.data.di

import com.andersenlab.easyfin.core.domain.repository.LocalUserRepository
import com.andersenlab.easyfin.core.data.repository.LocalUserRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
internal interface PreferencesBindsModule {

    @Binds
    @Singleton
    fun bindLocalUserRepository(localUserRepositoryImpl: LocalUserRepositoryImpl): LocalUserRepository
}
