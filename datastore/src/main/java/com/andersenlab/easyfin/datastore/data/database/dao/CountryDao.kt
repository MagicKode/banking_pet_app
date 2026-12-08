package com.andersenlab.easyfin.datastore.data.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.REPLACE
import androidx.room.Query
import com.andersenlab.easyfin.datastore.data.database.entitiy.CountryEntity

@Dao
interface CountryDao {
    @Query("SELECT * FROM countries")
    suspend fun getAllCountries(): List<CountryEntity>

    @Insert(onConflict = REPLACE)
    suspend fun insertCountries(countries: List<CountryEntity>)

    @Query("DELETE FROM countries")
    suspend fun deleteAllCountries()
}
