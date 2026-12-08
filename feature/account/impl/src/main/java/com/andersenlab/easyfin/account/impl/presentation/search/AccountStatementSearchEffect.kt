package com.andersenlab.easyfin.account.impl.presentation.search

internal sealed interface AccountStatementSearchEffect {
    data object NavigateBack : AccountStatementSearchEffect
    data object ShowGenerationError : AccountStatementSearchEffect
}
