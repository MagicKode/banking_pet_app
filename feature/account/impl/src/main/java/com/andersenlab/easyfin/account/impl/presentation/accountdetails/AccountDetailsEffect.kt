package com.andersenlab.easyfin.account.impl.presentation.accountdetails

internal sealed interface AccountDetailsEffect {
    data object OnNavigateBackButton : AccountDetailsEffect
    data object NavigateToAccountStatementScreen : AccountDetailsEffect
    data object NavigateToMainPageScreen : AccountDetailsEffect
}
