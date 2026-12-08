package com.andersenlab.easyfin.otp.di.module

import com.andersenlab.easyfin.otp.data.repository.OtpRepositoryImpl
import com.andersenlab.easyfin.otp.domain.repository.OtpRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@InstallIn(SingletonComponent::class)
@Module
interface OtpBindsModule {

    @Binds
    fun bindOtpRepository(
        impl: OtpRepositoryImpl,
    ): OtpRepository
}
