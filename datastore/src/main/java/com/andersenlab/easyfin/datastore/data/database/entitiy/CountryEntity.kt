package com.andersenlab.easyfin.datastore.data.database.entitiy

@androidx.room.Entity(tableName = "countries")
data class CountryEntity(
    @androidx.room.PrimaryKey val countryCode: String,
    val name: String?,
    val flagRes: String?
)
