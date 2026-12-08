package com.andersenlab.easyfin.account.api.domain.model

import java.math.BigDecimal

data class Account(
    val clientId: String,
    val accountNumber: String,
    val balance: BigDecimal,
    val remainingCountOfCards: Int,
    val isMajor: Boolean,
    val isClosed: Boolean,
    val isAutoStatementEnabled: Boolean,
    val currency: Currency,
    val bic: String
)
