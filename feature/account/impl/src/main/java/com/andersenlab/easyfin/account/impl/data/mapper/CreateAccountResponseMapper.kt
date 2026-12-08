package com.andersenlab.easyfin.account.impl.data.mapper

import com.andersenlab.easyfin.account.api.domain.model.AccountProjectionWithNumber
import com.andersenlab.easyfin.account.impl.data.model.CreateAccountResponse

internal fun CreateAccountResponse.toAccountProjectionWithNumber(): AccountProjectionWithNumber {
    return AccountProjectionWithNumber(
        accountNumber = accountNumber,
    )
}
