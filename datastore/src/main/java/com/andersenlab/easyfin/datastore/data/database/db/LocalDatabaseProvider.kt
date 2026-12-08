package com.andersenlab.easyfin.datastore.data.database.db

import com.andersenlab.easyfin.datastore.data.database.dao.CountryDao
import com.andersenlab.easyfin.datastore.data.database.dao.PhotoDao
import javax.inject.Inject

class LocalDatabaseProvider @Inject constructor(
    private val localDatabase: LocalDatabase
) {
    fun getCountryDao(): CountryDao = localDatabase.countryDao()
    fun getPhotoDao(): PhotoDao = localDatabase.photoDao()
}
