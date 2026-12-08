package com.andersenlab.easyfin.core.data.di

import com.andersenlab.easyfin.core.data.repository.RegistrationSessionRepositoryImpl
import com.andersenlab.easyfin.core.domain.repository.RegistrationSessionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal interface DataBindsModule {

    @Binds
    @Singleton
    fun bindRegistrationSessionRepository(
        impl: RegistrationSessionRepositoryImpl
    ): RegistrationSessionRepository

    /*@Binds
    fun bindNbpRepository(
        impl: NbpRepositoryImpl,
    ): NbpRepository*/
}
