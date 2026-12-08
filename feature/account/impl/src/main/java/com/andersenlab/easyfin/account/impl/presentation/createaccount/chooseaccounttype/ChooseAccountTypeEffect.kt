package com.andersenlab.easyfin.account.impl.presentation.createaccount.chooseaccounttype

internal sealed interface ChooseAccountTypeEffect {
    data object OnNavigateBackButton : ChooseAccountTypeEffect
    data object NavigateToSelectCurrencyScreen : ChooseAccountTypeEffect
    data object NavigateToConfirmAccountCreationScreen : ChooseAccountTypeEffect
}
