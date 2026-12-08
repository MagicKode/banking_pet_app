package com.andersenlab.easyfin.authorization.data.cache_manager

import com.andersenlab.easyfin.datastore.data.database.db.LocalDatabaseProvider
import com.andersenlab.easyfin.authorization.data.mapper.CountryEntityMapper.toDomain
import com.andersenlab.easyfin.authorization.data.mapper.CountryEntityMapper.toEntity
import com.andersenlab.easyfin.authorization.domain.model.Country
import javax.inject.Inject

internal class CountryCacheManagerImpl @Inject constructor(
    private val localDatabaseProvider: LocalDatabaseProvider,
) : CountryCacheManager {

    override suspend fun getCachedCountries(): List<Country> {
        val cachedCountries = localDatabaseProvider.getCountryDao().getAllCountries().map { it.toDomain() }
        return cachedCountries
    }

    override suspend fun saveCountriesToCache(countries: List<Country>) {
        localDatabaseProvider.getCountryDao().insertCountries(countries.map { it.toEntity() })
    }

    override suspend fun clearCachedCountries() {
        localDatabaseProvider.getCountryDao().deleteAllCountries()
    }
}
