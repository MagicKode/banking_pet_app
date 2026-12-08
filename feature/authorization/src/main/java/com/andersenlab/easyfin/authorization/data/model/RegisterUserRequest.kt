package com.andersenlab.easyfin.authorization.data.model

import com.google.gson.annotations.SerializedName

internal class RegisterUserRequest(
    @SerializedName("firstName")
    val firstName: String,
    @SerializedName("middleName")
    val middleName: String,
    @SerializedName("lastName")
    val lastName: String,
    @SerializedName("dateOfBirth")
    val dateOfBirth: String,
    @SerializedName("pesel")
    val pesel: String,
    @SerializedName("phoneNumber")
    val phoneNumber: String,
    @SerializedName("email")
    val email: String,
    @SerializedName("addresses")
    val addresses: List<AddressRequest>,
    @SerializedName("documents")
    val documents: List<DocumentRequest>,
    @SerializedName("photoSelfie")
    val photoSelfie: PhotoRequest
)
