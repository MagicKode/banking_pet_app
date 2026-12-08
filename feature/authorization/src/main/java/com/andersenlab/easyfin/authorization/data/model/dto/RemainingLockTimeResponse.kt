package com.andersenlab.easyfin.authorization.data.model.dto

import com.google.gson.annotations.SerializedName

data class RemainingLockTimeResponse(
    @SerializedName("pesel")
    val pesel: String,
    @SerializedName("isBlocked")
    val isBlocked: Boolean,
    @SerializedName("blockTimeRemainingSeconds")
    val blockingTimeRemainingSeconds: Int,
)
