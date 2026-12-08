package com.andersenlab.easyfin.account.impl.data.model

internal class UpdateAccountRequestBody(
    val isMajor: Boolean? = null,
    val isClosed: Boolean? = null,
    val isAutoStatementEnabled: Boolean? = null,
)
