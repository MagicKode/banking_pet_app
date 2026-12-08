package com.andersenlab.easyfin.account.impl.data.repository

import com.andersenlab.easyfin.account.impl.domain.model.AccountCreationParameters
import com.andersenlab.easyfin.account.impl.domain.repository.CreateAccountSessionRepository
import javax.inject.Inject

internal class CreateAccountSessionRepositoryImpl @Inject constructor() : CreateAccountSessionRepository {

    private var accountCreationParameters: AccountCreationParameters? = AccountCreationParameters()

    override fun produceInitParameters() {
        accountCreationParameters = AccountCreationParameters()
    }

    override fun getAccountCreationParameters(): AccountCreationParameters? {
        return accountCreationParameters
    }

    override fun updateAccountCreationParameters(update: AccountCreationParameters.() -> AccountCreationParameters) {
        accountCreationParameters = accountCreationParameters?.update()
    }

    override fun clear() {
        accountCreationParameters = null
    }
}
