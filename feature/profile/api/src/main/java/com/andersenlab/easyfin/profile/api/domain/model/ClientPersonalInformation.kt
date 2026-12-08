package com.andersenlab.easyfin.profile.api.domain.model

data class ClientPersonalInformation(
    val firstName: String,
    val middleName: String?,
    val lastName: String,
    val dateOfBirth: String,
    val pesel: String
)
