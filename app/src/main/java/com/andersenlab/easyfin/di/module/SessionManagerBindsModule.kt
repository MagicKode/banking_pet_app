package com.andersenlab.easyfin.di.module

import com.andersenlab.easyfin.core.domain.SessionManager
import com.andersenlab.easyfin.core.data.SessionManagerImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@InstallIn(SingletonComponent::class)
@Module
interface SessionManagerBindsModule {

    @Binds
    fun bindSessionManager(
        iml: SessionManagerImpl
    ): SessionManager
}
