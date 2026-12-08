package com.andersenlab.easyfin.account.impl.presentation.accountFilter

import androidx.compose.foundation.text.input.TextFieldState
import com.andersenlab.easyfin.account.impl.domain.model.AccountFilterByDate
import com.andersenlab.easyfin.account.impl.domain.model.AccountFilterByType
import com.andersenlab.easyfin.account.impl.domain.model.AccountSortByAmount
import com.andersenlab.easyfin.account.impl.domain.model.ActiveInputForDate
import com.andersenlab.easyfin.transaction.api.domain.model.Transaction
import com.andersenlab.easyfin.transaction.api.presentation.getFakeTransactions

data class AccountFilterState(
    val transactionsList: List<Transaction> = getFakeTransactions(),
    val filterByType: AccountFilterByType = AccountFilterByType.ALL_TRANSACTIONS,
    val filterByDate: AccountFilterByDate = AccountFilterByDate.PAST_WEEK,
    val isDatePickerFieldsActive: Boolean = false,
    val isDataPickerActive: Boolean = false,
    val activeInputForDate: ActiveInputForDate? = null,
    val filterByStartDate: TextFieldState = TextFieldState(),
    val filterByEndDate: TextFieldState = TextFieldState(),
    val filterByMinAmount: TextFieldState = TextFieldState(""),
    val filterByMaxAmount: TextFieldState = TextFieldState(""),
    val isFilterByAmountActive: Boolean = false,
    val filteredItems: List<Transaction> = emptyList(),
    val sortDirection: AccountSortByAmount = AccountSortByAmount.ASCENDING,
)
