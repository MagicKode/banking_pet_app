package com.andersenlab.easyfin.account.api.domain.usecase

import com.andersenlab.easyfin.account.api.domain.model.Account
import com.andersenlab.easyfin.account.api.domain.repository.AccountRepository
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.model.RootError
import javax.inject.Inject

class MakeAccountMajorUseCase @Inject constructor(
    private val accountRepository: AccountRepository
) {
    suspend operator fun invoke(isMajor: Boolean, account: Account): Result<Unit, RootError> {

        val updateResponse = accountRepository.updateAccountDetails(
            accountNumber = account.accountNumber,
            isAutoStatementEnabled = account.isAutoStatementEnabled,
            isClosed = account.isClosed,
            isMajor = isMajor,
        )

        return when (updateResponse) {
            is Result.Success -> Result.Success(Unit)
            is Result.Error -> Result.Error(RootError.NetworkError.UNKNOWN)
        }
    }
}
