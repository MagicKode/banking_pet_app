package com.andersenlab.easyfin.account.impl.presentation.accountdetails

import androidx.compose.runtime.Stable
import com.andersenlab.easyfin.account.api.domain.model.Account
import com.andersenlab.easyfin.account.impl.presentation.accountdetails.tabs.AccountDetailsScreenNavTabs
import com.andersenlab.easyfin.card.api.domain.model.Card
import com.andersenlab.easyfin.core.domain.model.LoadingState
import com.andersenlab.easyfin.transaction.api.domain.model.Transaction
import kotlin.enums.EnumEntries

@Stable
internal data class AccountDetailsState(
    val accountWithCards: Map<Account, List<Card>> = emptyMap(),
    val transactions: List<Transaction> = emptyList(),
    val selectedTabIndex: Int = 0,
    val tabs: EnumEntries<AccountDetailsScreenNavTabs> = AccountDetailsScreenNavTabs.entries,
    val isError: Boolean = false,
    val isMakeAccountMajorDialogActive: Boolean = false,
    val isMakeAccountMajorSuccessNotificationActive: Boolean = false,
    val isCloseAccountDialogActive: Boolean = false,
    val isConfirmAccountCloseDialogActive: Boolean = false,
    val isShowErrorDialog: Boolean = false,
    val loadingState: LoadingState = LoadingState.Loading,
    val isShowDeleteAccountProgress: Boolean = false,
)
