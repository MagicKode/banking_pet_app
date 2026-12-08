package com.andersenlab.easyfin.account.impl.presentation.createaccount.selectaccountcurrency

internal sealed interface SelectAccountCurrencyEffect {
    data object OnNavigateBackButton : SelectAccountCurrencyEffect
    data object OnContinueButton : SelectAccountCurrencyEffect
}
