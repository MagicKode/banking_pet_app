package com.andersenlab.easyfin.account.impl.presentation.newstatement

import com.andersenlab.easyfin.transaction.api.domain.model.Transaction
import com.andersenlab.easyfin.transaction.api.presentation.getFakeTransactions

internal data class NewAccountStatementState(
    val transactionsList: List<Transaction> = getFakeTransactions(), // ToDo remove when implementing BE for transaction data
)
