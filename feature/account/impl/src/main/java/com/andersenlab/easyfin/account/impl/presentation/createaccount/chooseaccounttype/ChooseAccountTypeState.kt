package com.andersenlab.easyfin.account.impl.presentation.createaccount.chooseaccounttype

import com.andersenlab.easyfin.account.api.presentation.AccountCardUiModel

internal data class ChooseAccountTypeState(
    val accountTypes: List<AccountCardUiModel> = AccountCardUiModel.LIST_OF_ACCOUNT_TYPES,
    val selectedAccountType: AccountCardUiModel? = null,
    val isContinueButtonEnabled: Boolean = false,
)
