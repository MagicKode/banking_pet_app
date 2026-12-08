package com.andersenlab.easyfin.account.impl.di

import com.andersenlab.easyfin.account.api.domain.repository.AccountRepository
import com.andersenlab.easyfin.account.impl.data.api.AccountApiService
import com.andersenlab.easyfin.account.impl.data.repository.AccountRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit

@InstallIn(SingletonComponent::class)
@Module
internal class AccountModule {

    @Provides
    fun provideAccountService(retrofit: Retrofit): AccountApiService {
        return retrofit.create(AccountApiService::class.java)
    }

    @Provides
    fun provideAccountRepository(
        accountApiService: AccountApiService,
    ): AccountRepository {
        return AccountRepositoryImpl(apiService = accountApiService)
    }
}
