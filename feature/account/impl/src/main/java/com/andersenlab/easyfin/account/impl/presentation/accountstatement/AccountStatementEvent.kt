package com.andersenlab.easyfin.account.impl.presentation.accountstatement

import com.andersenlab.easyfin.account.api.domain.model.Account

internal sealed interface AccountStatementEvent {
    data class OnLoadAccount(val accountNumber: String) : AccountStatementEvent
    data class OnToggle(val value: Boolean, val account: Account) : AccountStatementEvent
    data object OnDismissErrorDialog : AccountStatementEvent
    data object OnCloseActivatedDialog : AccountStatementEvent
    data object OnCloseDeactivatedDialog : AccountStatementEvent
    data object OnNavigateBackButton : AccountStatementEvent
    data object OnGenerateNewStatementClick : AccountStatementEvent
}
