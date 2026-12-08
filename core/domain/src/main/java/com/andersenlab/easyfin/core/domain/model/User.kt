package com.andersenlab.easyfin.core.domain.model

data class User(
    val firstName: String = "",
    val middleName: String = "",
    val lastName: String = "",
    val dateOfBirth: String = "",
    val pesel: String = "",
    val passportCountry: String = "",
    val documentNumber: String = "",
    val residentialAddress: String = "",
    val password: String = "",
    val phoneNumber: String = "",
    val email: String = "",
    val postcode: String = "",
    val streetName: String = "",
    val buildingNumber: String = "",
    val apartmentNumber: String = "",
    val city: String = "",
    val country: String = "",
    val idDocumentType: String = "",
    val issueDate: String = "",
    val expiryDate: String = "",
)
