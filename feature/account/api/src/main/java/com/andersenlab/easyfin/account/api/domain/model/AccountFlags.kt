package com.andersenlab.easyfin.account.api.domain.model

data class AccountFlags(
    val accountNumber: String,
    val isMajor: Boolean,
    val isClosed: Boolean,
    val isAutoStatementEnabled: Boolean,
)
