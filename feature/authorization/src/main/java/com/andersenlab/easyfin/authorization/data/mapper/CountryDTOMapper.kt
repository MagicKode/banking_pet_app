package com.andersenlab.easyfin.authorization.data.mapper

import com.andersenlab.easyfin.authorization.data.model.CountryDTO
import com.andersenlab.easyfin.authorization.domain.model.Country

internal fun List<CountryDTO>.toCountryList(): List<Country> {
    return this.map { it.toCountry() }
}

private fun CountryDTO.toCountry(): Country {
    return Country(
        name = this.name,
        countryCode = this.countryCode,
        flagUrl = this.flagUrl
    )
}
