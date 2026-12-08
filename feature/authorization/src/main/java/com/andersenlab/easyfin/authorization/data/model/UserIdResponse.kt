package com.andersenlab.easyfin.authorization.data.model

import com.google.gson.annotations.SerializedName

internal class UserIdResponse(
    @SerializedName("userId")
    val userId: String? = null,
    @SerializedName("userSub")
    val userSub: String? = null,
    @SerializedName("email")
    val email: String? = null,
)
