package com.andersenlab.easyfin.account.impl.presentation.newstatement

internal sealed interface NewAccountStatementEvent {
    data object OnNavigateBackButton : NewAccountStatementEvent
    data object OnFilterButton : NewAccountStatementEvent
}
