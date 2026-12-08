package com.andersenlab.easyfin.datastore.data.database.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.andersenlab.easyfin.datastore.data.database.dao.CountryDao
import com.andersenlab.easyfin.datastore.data.database.dao.PhotoDao
import com.andersenlab.easyfin.datastore.data.database.entitiy.CountryEntity
import com.andersenlab.easyfin.datastore.data.database.entitiy.PhotoEntity

@Database(entities = [CountryEntity::class, PhotoEntity::class], version = 2, exportSchema = false)
abstract class LocalDatabase : RoomDatabase() {

    abstract fun countryDao(): CountryDao
    abstract fun photoDao(): PhotoDao
}
