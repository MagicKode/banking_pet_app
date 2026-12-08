package com.andersenlab.easyfin.account.impl.presentation.accountdetails

import com.andersenlab.easyfin.account.api.domain.model.Account
import com.andersenlab.easyfin.card.api.domain.model.Card

internal sealed interface AccountDetailsUIState {
    object Loading : AccountDetailsUIState
    object Error : AccountDetailsUIState
    class Success(val account: Map<Account, List<Card>>) : AccountDetailsUIState
}
