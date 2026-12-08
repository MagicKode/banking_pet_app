package com.andersenlab.easyfin.core.data.di

// Temporary is not used in App

/*@InstallIn(SingletonComponent::class)
@Module
internal class NbpNetworkModule {

    @Provides
    @Singleton
    @NbpRetrofit
    fun provideNbpRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .addCallAdapterFactory(ApiResultCallAdapterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideNbpApiService(@NbpRetrofit retrofit: Retrofit): NbpApiService {
        return retrofit.create(NbpApiService::class.java)
    }

    companion object {
        private const val BASE_URL = "https://api.nbp.pl/api/"
    }
}*/
