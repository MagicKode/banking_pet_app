package com.andersenlab.easyfin.authorization.data.model.dto

import com.google.gson.annotations.SerializedName

data class UserResponse(
    @SerializedName("pesel")
    val pesel: String,
    @SerializedName("accessToken")
    val accessToken: String,
)
