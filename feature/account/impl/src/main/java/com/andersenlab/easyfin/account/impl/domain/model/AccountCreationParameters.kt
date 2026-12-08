package com.andersenlab.easyfin.account.impl.domain.model

import com.andersenlab.easyfin.account.api.domain.model.AccountType
import com.andersenlab.easyfin.account.api.domain.model.Currency

internal data class AccountCreationParameters(
    val accountType: AccountType? = null,
    val accountCurrency: Currency? = null,
    val isPrivacyPolicyAccepted: Boolean = false,
    val newAccountNumber: String? = null,
)
