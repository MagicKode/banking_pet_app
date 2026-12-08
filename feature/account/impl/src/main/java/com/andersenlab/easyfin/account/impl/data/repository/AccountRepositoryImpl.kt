package com.andersenlab.easyfin.account.impl.data.repository

import com.andersenlab.easyfin.account.api.domain.model.Account
import com.andersenlab.easyfin.account.api.domain.model.AccountFlags
import com.andersenlab.easyfin.account.api.domain.model.AccountProjection
import com.andersenlab.easyfin.account.api.domain.model.AccountProjectionWithNumber
import com.andersenlab.easyfin.account.api.domain.repository.AccountRepository
import com.andersenlab.easyfin.account.impl.data.api.AccountApiService
import com.andersenlab.easyfin.account.impl.data.mapper.toAccount
import com.andersenlab.easyfin.account.impl.data.mapper.toAccountFlags
import com.andersenlab.easyfin.account.impl.data.mapper.toAccountProjection
import com.andersenlab.easyfin.account.impl.data.mapper.toAccountProjectionWithNumber
import com.andersenlab.easyfin.account.impl.data.model.CreateAccountRequestBody
import com.andersenlab.easyfin.account.impl.data.model.UpdateAccountRequestBody
import com.andersenlab.easyfin.core.data.utils.apiExecute
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.model.RootError
import javax.inject.Inject

internal class AccountRepositoryImpl @Inject constructor(
    private val apiService: AccountApiService,
) : AccountRepository {

    override suspend fun fetchUserAccountsById(userId: String): Result<List<AccountProjection>, RootError> =
        apiExecute { apiService.fetchUserAccountsById(userId) }
            .map { it.accounts.map { accountProjectionResponse -> accountProjectionResponse.toAccountProjection() } }

    override suspend fun getAccountDetailsByAccountNumber(accountNumber: String): Result<Account, RootError> =
        apiExecute { apiService.getAccountDetailsByAccountNumber(accountNumber) }
            .map { it.toAccount() }

    override suspend fun updateAccountDetails(
        accountNumber: String,
        isMajor: Boolean,
        isClosed: Boolean,
        isAutoStatementEnabled: Boolean
    ): Result<AccountFlags, RootError> {

        val accountRequest = UpdateAccountRequestBody(
            isMajor = isMajor,
            isClosed = isClosed,
            isAutoStatementEnabled = isAutoStatementEnabled
        )
        return apiExecute { apiService.updateAccountDetails(accountNumber = accountNumber, request = accountRequest) }
            .map { it.toAccountFlags() }
    }

    override suspend fun createAccount(
        clientSub: String,
        accountType: String,
        currency: String,
    ): Result<AccountProjectionWithNumber, RootError> {
        val createAccountRequestBody = CreateAccountRequestBody(
            clientSub = clientSub,
            accountType = accountType,
            currency = currency,
        )
        return apiExecute {
            apiService.createAccount(request = createAccountRequestBody)
        }.map { it.toAccountProjectionWithNumber() }
    }
}
