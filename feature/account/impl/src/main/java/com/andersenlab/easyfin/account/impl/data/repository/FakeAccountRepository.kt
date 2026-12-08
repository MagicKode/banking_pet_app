package com.andersenlab.easyfin.account.impl.data.repository

import com.andersenlab.easyfin.account.api.domain.model.Account
import com.andersenlab.easyfin.account.api.domain.model.AccountFlags
import com.andersenlab.easyfin.account.api.domain.model.AccountProjection
import com.andersenlab.easyfin.account.api.domain.model.AccountProjectionWithNumber
import com.andersenlab.easyfin.account.api.domain.repository.AccountRepository
import com.andersenlab.easyfin.account.impl.data.mapper.toAccount
import com.andersenlab.easyfin.account.impl.data.mapper.toAccountProjection
import com.andersenlab.easyfin.account.impl.data.model.AccountDetailsResponse
import com.andersenlab.easyfin.account.impl.data.model.AccountProjectionResponse
import com.andersenlab.easyfin.account.impl.data.model.AccountsResponse
import com.andersenlab.easyfin.core.domain.model.RootError
import com.andersenlab.easyfin.core.domain.model.Result
import javax.inject.Inject

internal class FakeAccountRepository @Inject constructor() : AccountRepository {

    override suspend fun fetchUserAccountsById(userId: String): Result<List<AccountProjection>, RootError> {
        val accountProjectionResponse = AccountsResponse(
            listOf(
                AccountProjectionResponse("C12345", "0", "US123"),
                AccountProjectionResponse("C12345", "1", "US456"),
                AccountProjectionResponse("C12345", "2", "US789")
            )
        )

        val accountProjections = accountProjectionResponse.accounts.map { it.toAccountProjection() }
        return Result.Success(accountProjections)
    }

    override suspend fun getAccountDetailsByAccountNumber(accountNumber: String): Result<Account, RootError> {
        val accountResponse = when (accountNumber) {
            "US123" -> AccountDetailsResponse(
                clientId = "C12345",
                accountNumber = "US123",
                balance = 1200.50,
                remainingCountOfCards = 2,
                isClosed = false,
                isMajor = false,
                isAutoStatementEnabled = false,
                currency = "USD",
                bic = "0"
            )

            "US456" -> AccountDetailsResponse(
                clientId = "C12345",
                accountNumber = "US456",
                balance = 24657.08,
                remainingCountOfCards = 3,
                currency = "USD",
                bic = "1"
            )

            "US789" -> AccountDetailsResponse(
                clientId = "C12345",
                accountNumber = "US789",
                balance = 88888.08,
                remainingCountOfCards = 0,
                currency = "USD",
                bic = "2"
            )

            else -> return Result.Error(RootError.NetworkError.DATA_NOT_FOUND)
        }

        return Result.Success(accountResponse.toAccount())
    }

    override suspend fun updateAccountDetails(
        accountNumber: String,
        isMajor: Boolean,
        isClosed: Boolean,
        isAutoStatementEnabled: Boolean
    ): Result<AccountFlags, RootError> {
        return Result.Success(
            AccountFlags(
                accountNumber = accountNumber,
                isMajor = isMajor,
                isClosed = isClosed,
                isAutoStatementEnabled = isAutoStatementEnabled
            )
        )
    }

    override suspend fun createAccount(
        clientSub: String,
        accountType: String,
        currency: String
    ): Result<AccountProjectionWithNumber, RootError> {
        return Result.Success(
            AccountProjectionWithNumber(
                accountNumber = "12345",
            )
        )
    }
}
