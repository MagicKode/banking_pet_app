package com.andersenlab.easyfin.authorization.data.model

import com.google.gson.annotations.SerializedName

data class CountryDTO(
    @SerializedName("name") val name: String? = null,
    @SerializedName("countryCode") val countryCode: String? = null,
    @SerializedName("flagUrl") val flagUrl: String? = null
)
