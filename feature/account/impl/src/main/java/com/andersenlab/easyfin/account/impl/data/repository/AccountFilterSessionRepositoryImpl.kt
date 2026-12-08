package com.andersenlab.easyfin.account.impl.data.repository

import com.andersenlab.easyfin.account.impl.domain.model.AccountFilter
import com.andersenlab.easyfin.account.impl.domain.repository.AccountFilterSessionRepository
import javax.inject.Inject

class AccountFilterSessionRepositoryImpl @Inject constructor() : AccountFilterSessionRepository {
    private var accountFilterParameters: AccountFilter = AccountFilter()
    override fun setAccountFilter(accountFilter: AccountFilter) {
        accountFilterParameters = accountFilter
    }

    override fun getAccountFilter(): AccountFilter {
        return accountFilterParameters
    }
}
