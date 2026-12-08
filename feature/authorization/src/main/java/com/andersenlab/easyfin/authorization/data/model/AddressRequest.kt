package com.andersenlab.easyfin.authorization.data.model

import com.google.gson.annotations.SerializedName

internal class AddressRequest(
    @SerializedName("addressType")
    val addressType: String = "",
    @SerializedName("postcode")
    val postcode: String = "",
    @SerializedName("streetName")
    val streetName: String,
    @SerializedName("buildingNumber")
    val buildingNumber: String,
    @SerializedName("apartmentNumber")
    val apartmentNumber: String = "",
    @SerializedName("city")
    val city: String
)
