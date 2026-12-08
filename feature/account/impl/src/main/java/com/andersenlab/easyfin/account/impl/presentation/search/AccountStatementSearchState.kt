package com.andersenlab.easyfin.account.impl.presentation.search

import com.andersenlab.easyfin.transaction.api.domain.model.Transaction

internal data class AccountStatementSearchState(
    val searchQuery: String = "",
    val filteredTransactions: List<Transaction> = emptyList(),
    val isLoading: Boolean = false,
    val filterChipsList: List<Any> = emptyList(),
)
