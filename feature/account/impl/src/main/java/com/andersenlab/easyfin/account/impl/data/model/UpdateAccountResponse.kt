package com.andersenlab.easyfin.account.impl.data.model

internal class UpdateAccountResponse(
    val accountNumber: String? = null,
    val isMajor: Boolean? = null,
    val isClosed: Boolean? = null,
    val isAutoStatementEnabled: Boolean? = null,
)
