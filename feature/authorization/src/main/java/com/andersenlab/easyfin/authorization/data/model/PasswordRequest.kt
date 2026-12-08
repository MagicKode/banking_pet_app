package com.andersenlab.easyfin.authorization.data.model

import com.google.gson.annotations.SerializedName

internal class PasswordRequest(
    @SerializedName("password")
    val password: String
)
