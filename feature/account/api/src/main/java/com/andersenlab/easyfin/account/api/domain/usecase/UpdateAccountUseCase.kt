package com.andersenlab.easyfin.account.api.domain.usecase

import com.andersenlab.easyfin.account.api.domain.model.Account
import com.andersenlab.easyfin.account.api.domain.repository.AccountRepository
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.model.RootError
import javax.inject.Inject

class UpdateAccountUseCase @Inject constructor(
    private val accountRepository: AccountRepository
) {

    suspend operator fun invoke(isAutoStatementEnabled: Boolean, account: Account): Result<Account, RootError> {

        val updateResponse = accountRepository.updateAccountDetails(
            account.accountNumber,
            account.isMajor,
            account.isClosed,
            isAutoStatementEnabled
        )

        return when (updateResponse) {
            is Result.Success -> {
                Result.Success(account.copy(isAutoStatementEnabled = updateResponse.data.isAutoStatementEnabled))
            }

            is Result.Error -> Result.Error(updateResponse.error)
        }
    }
}
