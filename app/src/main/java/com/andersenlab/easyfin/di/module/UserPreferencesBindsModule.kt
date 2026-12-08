package com.andersenlab.easyfin.di.module

import com.andersenlab.easyfin.core.domain.repository.UserRepository
import com.andersenlab.easyfin.core.data.repository.UserRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
interface UserPreferencesBindsModule {

    @Binds
    @Singleton
    fun provideUserRepository(
       impl: UserRepositoryImpl
    ): UserRepository
}
