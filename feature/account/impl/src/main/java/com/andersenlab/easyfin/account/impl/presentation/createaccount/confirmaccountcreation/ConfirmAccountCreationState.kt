package com.andersenlab.easyfin.account.impl.presentation.createaccount.confirmaccountcreation

import com.andersenlab.easyfin.account.api.presentation.AccountCardUiModel
import com.andersenlab.easyfin.core.domain.model.LoadingState

internal data class ConfirmAccountCreationState(
    val accountOptions: AccountCardUiModel = AccountCardUiModel.Current,
    val loadingState: LoadingState = LoadingState.Loading,
    val isContinueButtonEnabled: Boolean = false,
    val isPolicyAccepted: Boolean = false,
    val isNotificationAfterCreationActive: Boolean = false,
)
