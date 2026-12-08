package com.andersenlab.easyfin.account.impl.presentation.newstatement

internal sealed interface NewAccountStatementEffect {
    data object NavigateBack : NewAccountStatementEffect
    data object NavigateOnFilter : NewAccountStatementEffect
}
