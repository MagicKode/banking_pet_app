package com.andersenlab.easyfin.account.impl.presentation.createaccount.selectaccountcurrency

internal sealed interface SelectAccountCurrencyEvent {
    data object OnNavigateBackButton : SelectAccountCurrencyEvent
    data object OnContinueButton : SelectAccountCurrencyEvent
    data class SelectCurrency(val currency: CurrencyOptions) : SelectAccountCurrencyEvent
}
