package com.andersenlab.easyfin.account.impl.presentation.createaccount.chooseaccounttype

import com.andersenlab.easyfin.account.api.presentation.AccountCardUiModel

internal sealed interface ChooseAccountTypeEvent {
    data object OnNavigateBackButton : ChooseAccountTypeEvent
    data object OnContinueButton : ChooseAccountTypeEvent
    data class ChooseAccount(val newAccountType: AccountCardUiModel) : ChooseAccountTypeEvent
}
