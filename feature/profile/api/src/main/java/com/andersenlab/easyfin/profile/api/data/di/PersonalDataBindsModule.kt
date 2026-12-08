package com.andersenlab.easyfin.profile.api.data.di

import com.andersenlab.easyfin.profile.api.data.repository.PersonalDataRepositoryImpl
import com.andersenlab.easyfin.profile.api.domain.repository.PersonalDataRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@InstallIn(SingletonComponent::class)
@Module
internal abstract class PersonalDataBindsModule {

    @Binds
    abstract fun bindPersonalDataRepository(
        personalDataRepositoryImpl: PersonalDataRepositoryImpl
    ): PersonalDataRepository
}
