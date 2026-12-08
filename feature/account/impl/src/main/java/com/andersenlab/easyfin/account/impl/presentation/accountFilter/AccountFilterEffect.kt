package com.andersenlab.easyfin.account.impl.presentation.accountFilter

internal sealed interface AccountFilterEffect {
    data object NavigateBack : AccountFilterEffect
    data object NavigateToSearchScreen : AccountFilterEffect
}
