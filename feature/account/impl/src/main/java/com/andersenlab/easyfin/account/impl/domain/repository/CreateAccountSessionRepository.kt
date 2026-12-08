package com.andersenlab.easyfin.account.impl.domain.repository

import com.andersenlab.easyfin.account.impl.domain.model.AccountCreationParameters

internal interface CreateAccountSessionRepository {
    fun produceInitParameters()
    fun getAccountCreationParameters(): AccountCreationParameters?
    fun updateAccountCreationParameters(update: AccountCreationParameters.() -> AccountCreationParameters)
    fun clear()
}
