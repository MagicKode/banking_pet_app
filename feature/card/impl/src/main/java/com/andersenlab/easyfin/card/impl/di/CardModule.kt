package com.andersenlab.easyfin.card.impl.di

import com.andersenlab.easyfin.card.api.domain.repository.CardRepository
import com.andersenlab.easyfin.card.impl.data.api.CardApiService
import com.andersenlab.easyfin.card.impl.data.repository.CardRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit

@InstallIn(SingletonComponent::class)
@Module
internal class CardModule {

    @Provides
    fun provideCardRepository(
        apiService: CardApiService,
    ): CardRepository {
        return CardRepositoryImpl(apiService = apiService)
    }

    @Provides
    fun provideCardService(retrofit: Retrofit): CardApiService {
        return retrofit.create(CardApiService::class.java)
    }
}
