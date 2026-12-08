package com.andersenlab.easyfin.account.impl.data.model

internal class AccountDetailsResponse(
    val clientId: String? = null,
    val accountNumber: String? = null,
    val balance: Double? = null,
    val remainingCountOfCards: Int? = null,
    val isMajor: Boolean? = null,
    val isClosed: Boolean? = null,
    val isAutoStatementEnabled: Boolean? = null,
    val currency: String? = null,
    val bic: String? = null
)
