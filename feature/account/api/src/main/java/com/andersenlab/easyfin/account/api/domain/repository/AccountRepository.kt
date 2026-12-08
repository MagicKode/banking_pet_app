package com.andersenlab.easyfin.account.api.domain.repository

import com.andersenlab.easyfin.account.api.domain.model.Account
import com.andersenlab.easyfin.account.api.domain.model.AccountFlags
import com.andersenlab.easyfin.account.api.domain.model.AccountProjection
import com.andersenlab.easyfin.account.api.domain.model.AccountProjectionWithNumber
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.model.RootError

interface AccountRepository {

    suspend fun fetchUserAccountsById(userId: String): Result<List<AccountProjection>, RootError>
    suspend fun getAccountDetailsByAccountNumber(accountNumber: String): Result<Account, RootError>
    suspend fun updateAccountDetails(
        accountNumber: String,
        isMajor: Boolean,
        isClosed: Boolean,
        isAutoStatementEnabled: Boolean
    ): Result<AccountFlags, RootError>
    suspend fun createAccount(
        clientSub: String,
        accountType: String,
        currency: String,
    ): Result<AccountProjectionWithNumber, RootError>
}
