package com.andersenlab.easyfin.authorization.data.model

import com.google.gson.annotations.SerializedName

internal class RegisterUserResponse(
    @SerializedName("id")
    val userId: String? = null,
    @SerializedName("firstName")
    val firstName: String? = null,
    @SerializedName("lastName")
    val lastName: String? = null
)
