package com.andersenlab.easyfin.otp.di.module

import com.andersenlab.easyfin.otp.data.api.OtpService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit

@InstallIn(SingletonComponent::class)
@Module
class OtpModule {

    @Provides
    fun provideAuthorizationService(retrofit: Retrofit): OtpService {
        return retrofit.create(OtpService::class.java)
    }
}
