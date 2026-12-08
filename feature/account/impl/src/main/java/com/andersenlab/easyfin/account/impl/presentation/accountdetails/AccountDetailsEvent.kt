package com.andersenlab.easyfin.account.impl.presentation.accountdetails

internal sealed interface AccountDetailsEvent {
    class OnClickTab(val index: Int) : AccountDetailsEvent
    object OnLoadLastTransaction : AccountDetailsEvent
    object ToggleMakeAccountMajorDialog : AccountDetailsEvent
    class MakeAccountMajor(val accountNumber: String) : AccountDetailsEvent
    object ToggleMakeAccountMajorNotification : AccountDetailsEvent
    object OnOpenAccountDialog : AccountDetailsEvent
    class OnConfirmCloseAccountDialog(val accountNumber: String) : AccountDetailsEvent
    object OnCloseAccountDialog : AccountDetailsEvent
    object OnOpenConfirmDialog : AccountDetailsEvent
    object OnCloseConfirmDialog : AccountDetailsEvent
    object OnNavigateBackButton : AccountDetailsEvent
    object OnClickAccountStatementTab : AccountDetailsEvent
    object OnCloseErrorDialog : AccountDetailsEvent
    class OnLoadAccounts(val accountNumber: String) : AccountDetailsEvent
}
