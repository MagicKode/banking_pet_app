package com.andersenlab.easyfin.profile.api.data.model

data class ClientResidentialAddressResponse(
    val postcode: String,
    val streetName: String,
    val buildingNumber: String,
    val apartmentNumber: String?,
    val city: String
)
