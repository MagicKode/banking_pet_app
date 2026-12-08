package com.andersenlab.easyfin.authorization.data.mapper

import com.andersenlab.easyfin.authorization.domain.model.Country
import com.andersenlab.easyfin.datastore.data.database.entitiy.CountryEntity

object CountryEntityMapper {
    fun CountryEntity.toDomain(): Country {
        return Country(
            name = name,
            countryCode = countryCode,
            flagUrl = flagRes
        )
    }

    fun Country.toEntity(): CountryEntity {
        return CountryEntity(
            name = name,
            countryCode = countryCode.toString(),
            flagRes = flagUrl
        )
    }
}
