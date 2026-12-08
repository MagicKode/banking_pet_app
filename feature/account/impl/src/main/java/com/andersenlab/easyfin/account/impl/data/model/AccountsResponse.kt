package com.andersenlab.easyfin.account.impl.data.model

import com.google.gson.annotations.SerializedName

internal class AccountsResponse(
    @SerializedName("accounts")
    val accounts: List<AccountProjectionResponse> = emptyList()
)
