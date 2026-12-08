package com.andersenlab.easyfin.account.impl.data.mapper

import com.andersenlab.easyfin.account.api.domain.model.Account
import com.andersenlab.easyfin.account.api.domain.model.Currency
import com.andersenlab.easyfin.account.impl.data.model.AccountDetailsResponse
import com.andersenlab.easyfin.core.domain.model.parseToEnum
import java.math.BigDecimal

internal fun AccountDetailsResponse.toAccount(): Account {
    return Account(
        clientId = clientId.orEmpty(),
        accountNumber = accountNumber.orEmpty(),
        balance = BigDecimal.valueOf(balance ?: 0.0),
        remainingCountOfCards = remainingCountOfCards ?: 0,
        isMajor = isMajor ?: false,
        isClosed = isClosed ?: false,
        isAutoStatementEnabled = isAutoStatementEnabled ?: false,
        currency = parseToEnum(currency, Currency.PLN),
        bic = bic.orEmpty()
    )
}
