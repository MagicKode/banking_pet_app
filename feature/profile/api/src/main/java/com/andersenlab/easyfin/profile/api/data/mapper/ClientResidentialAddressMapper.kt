package com.andersenlab.easyfin.profile.api.data.mapper

import com.andersenlab.easyfin.profile.api.data.model.ClientResidentialAddressResponse
import com.andersenlab.easyfin.profile.api.domain.model.ClientResidentialAddress

internal fun ClientResidentialAddressResponse.toClientResidentialAddress() =
    ClientResidentialAddress(
        postcode = postcode,
        street = streetName,
        buildingNumber = buildingNumber,
        apartmentNumber = apartmentNumber,
        city = city
    )
