package com.andersenlab.easyfin.account.api.domain.model

data class AccountProjection(
    val clientId: String,
    val bic: String,
    val accountNumber: String
)
