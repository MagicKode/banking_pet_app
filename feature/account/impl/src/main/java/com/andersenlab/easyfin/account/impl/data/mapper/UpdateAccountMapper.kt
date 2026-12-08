package com.andersenlab.easyfin.account.impl.data.mapper

import com.andersenlab.easyfin.account.api.domain.model.AccountFlags
import com.andersenlab.easyfin.account.impl.data.model.UpdateAccountResponse

internal fun UpdateAccountResponse.toAccountFlags(): AccountFlags =
    AccountFlags(
        accountNumber = accountNumber.orEmpty(),
        isMajor = isMajor ?: false,
        isClosed = isClosed ?: false,
        isAutoStatementEnabled = isAutoStatementEnabled ?: false
    )
