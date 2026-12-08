package com.andersenlab.easyfin.account.impl.presentation.accountstatement

internal sealed interface AccountStatementEffect {
    data object NavigateBack : AccountStatementEffect
    data object NavigateToGenerateNewStatement : AccountStatementEffect
}
