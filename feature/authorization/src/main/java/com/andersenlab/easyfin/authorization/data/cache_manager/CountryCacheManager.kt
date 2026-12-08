package com.andersenlab.easyfin.authorization.data.cache_manager

import com.andersenlab.easyfin.authorization.domain.model.Country

interface CountryCacheManager {
    suspend fun getCachedCountries(): List<Country>
    suspend fun saveCountriesToCache(countries: List<Country>)
    suspend fun clearCachedCountries()
}
