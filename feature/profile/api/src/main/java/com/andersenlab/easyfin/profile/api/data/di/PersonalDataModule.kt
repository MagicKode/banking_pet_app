package com.andersenlab.easyfin.profile.api.data.di

import com.andersenlab.easyfin.profile.api.data.api.PersonalDataService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module(includes = [PersonalDataBindsModule::class])
internal object PersonalDataModule {

    @Provides
    @Singleton
    fun providePersonalDataService(retrofit: Retrofit): PersonalDataService {
        return retrofit.create(PersonalDataService::class.java)
    }
}
