package com.andersenlab.easyfin.account.impl.domain.model

import com.andersenlab.easyfin.transaction.api.domain.model.Transaction

data class AccountFilter(
    val transactionType: AccountFilterByType = AccountFilterByType.ALL_TRANSACTIONS,
    val transactionDate: String = AccountFilterByDate.PAST_WEEK.toString(),
    val transactionAmount: String = "",
    val transactionSortDirection: AccountSortByAmount = AccountSortByAmount.ASCENDING,
    val transactionsList: List<Transaction> = listOf(),
)
