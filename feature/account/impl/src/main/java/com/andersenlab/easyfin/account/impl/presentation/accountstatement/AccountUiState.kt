package com.andersenlab.easyfin.account.impl.presentation.accountstatement

import com.andersenlab.easyfin.account.api.domain.model.Account

internal sealed class AccountUiState {
    object Loading : AccountUiState()
    object Error : AccountUiState()
    data class Success(val account: Account) : AccountUiState()
}
