package com.andersenlab.easyfin.profile.api.domain.model

data class ClientResidentialAddress(
    val postcode: String,
    val street: String,
    val buildingNumber: String,
    val apartmentNumber: String?,
    val city: String
)
