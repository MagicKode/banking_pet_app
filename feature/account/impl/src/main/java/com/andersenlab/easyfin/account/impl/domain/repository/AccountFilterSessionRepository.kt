package com.andersenlab.easyfin.account.impl.domain.repository

import com.andersenlab.easyfin.account.impl.domain.model.AccountFilter

interface AccountFilterSessionRepository {
    fun setAccountFilter(accountFilter: AccountFilter)
    fun getAccountFilter(): AccountFilter
}
