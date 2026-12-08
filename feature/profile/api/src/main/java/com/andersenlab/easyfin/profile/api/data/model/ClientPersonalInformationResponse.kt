package com.andersenlab.easyfin.profile.api.data.model

data class ClientPersonalInformationResponse(
    val firstName: String,
    val middleName: String?,
    val lastName: String,
    val dateOfBirth: String,
    val pesel: String
)
