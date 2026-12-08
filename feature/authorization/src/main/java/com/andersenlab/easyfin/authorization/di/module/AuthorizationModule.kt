package com.andersenlab.easyfin.authorization.di.module

import androidx.room.RoomDatabase
import com.andersenlab.easyfin.authorization.data.api.AuthorizationService
import com.andersenlab.easyfin.authorization.data.api.MockCountryApiService
import com.andersenlab.easyfin.authorization.data.cache_manager.CountryCacheManager
import com.andersenlab.easyfin.authorization.data.cache_manager.CountryCacheManagerImpl
import com.andersenlab.easyfin.datastore.data.database.db.LocalDatabaseProvider
import com.andersenlab.easyfin.core.RegexPatterns
import com.andersenlab.easyfin.core.di.qualifier.LatinQualifier
import com.andersenlab.easyfin.core.di.qualifier.PasswordQualifier
import com.andersenlab.easyfin.datastore.data.database.dao.CountryDao
import com.andersenlab.easyfin.datastore.data.database.db.LocalDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit

@InstallIn(SingletonComponent::class)
@Module(includes = [AuthorizationBindsModule::class])
internal class AuthorizationModule {

    @Provides
    @PasswordQualifier
    fun providePasswordRegex(): Regex {
        return Regex(RegexPatterns.PASSWORD)
    }

    @Provides
    @LatinQualifier
    fun provideLatinRegex(): Regex {
        return Regex(RegexPatterns.LATIN_CHARS)
    }

    @Provides
    fun provideCountryApiService(): MockCountryApiService {
        return MockCountryApiService()
    }

    @Provides
    fun provideAuthorizationService(retrofit: Retrofit): AuthorizationService {
        return retrofit.create(AuthorizationService::class.java)
    }

    @Provides
    fun provideCountryDao(roomDatabase: RoomDatabase): CountryDao {
        return (roomDatabase as LocalDatabase).countryDao()
    }

    @Provides
    fun provideCountryCacheManager(localDatabaseProvider: LocalDatabaseProvider): CountryCacheManager {
        return CountryCacheManagerImpl(
            localDatabaseProvider = localDatabaseProvider,
        )
    }
}
