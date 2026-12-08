package com.andersenlab.easyfin.authorization.di.module

import com.andersenlab.easyfin.authorization.data.repository.AuthorizationRepositoryImpl

import com.andersenlab.easyfin.authorization.domain.repository.AuthorizationRepository
import com.andersenlab.easyfin.authorization.domain.usecase.GetCountryUseCase
import com.andersenlab.easyfin.authorization.domain.usecase.impl.GetCountryUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@InstallIn(SingletonComponent::class)
@Module
internal interface AuthorizationBindsModule {

    @Binds
    fun bindCountryUseCase(
        countryUseCaseImpl: GetCountryUseCaseImpl
    ): GetCountryUseCase

    @Binds
    fun bindAuthorizationRepository(
        impl: AuthorizationRepositoryImpl,
    ): AuthorizationRepository
}
