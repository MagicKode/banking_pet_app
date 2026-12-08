package com.andersenlab.easyfin.card.impl.data.model

import com.google.gson.annotations.SerializedName

internal class AccountCardsResponse(
    @SerializedName("cardType")
    val cardType: String? = null,
    @SerializedName("cardStatus")
    val cardStatus: String? = null,
    @SerializedName("paymentSystem")
    val paymentSystem: String? = null,
    @SerializedName("lastFourDigits")
    val lastFourDigits: String? = null,
    @SerializedName("expiryDate")
    val expiryDate: String? = null
)
