package com.andersenlab.easyfin.account.impl.data.mapper

import com.andersenlab.easyfin.account.api.domain.model.AccountProjection
import com.andersenlab.easyfin.account.impl.data.model.AccountProjectionResponse

internal fun AccountProjectionResponse.toAccountProjection(): AccountProjection {
    return AccountProjection(
        clientId = clientId.orEmpty(),
        bic = bic.orEmpty(),
        accountNumber = accountNumber.orEmpty()
    )
}
