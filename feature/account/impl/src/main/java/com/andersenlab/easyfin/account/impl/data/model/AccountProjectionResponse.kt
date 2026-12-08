package com.andersenlab.easyfin.account.impl.data.model

import com.google.gson.annotations.SerializedName

internal class AccountProjectionResponse(
    @SerializedName("clientId")
    val clientId: String? = null,
    @SerializedName("bic")
    val bic: String? = null,
    @SerializedName("accountNumber")
    val accountNumber: String? = null
)
