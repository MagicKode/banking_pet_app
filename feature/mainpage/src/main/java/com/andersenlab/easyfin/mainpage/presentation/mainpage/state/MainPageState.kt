package com.andersenlab.easyfin.mainpage.presentation.mainpage.state

import androidx.compose.runtime.Stable
import com.andersenlab.easyfin.account.api.domain.model.Account
import com.andersenlab.easyfin.card.api.domain.model.Card
import com.andersenlab.easyfin.core.domain.model.LoadingState
import com.andersenlab.easyfin.mainpage.presentation.model.TemplateItem
import com.andersenlab.easyfin.transaction.api.domain.model.Transaction

@Stable
internal data class MainPageState(
    val accountsWithCards: Map<Account, List<Card>> = emptyMap(),
    val transactions: List<Transaction> = emptyList(),
    val templates: List<TemplateItem> = emptyList(),
    val loadingState: LoadingState = LoadingState.Loading,
//    val currencyRate: List<CurrencyRate> = emptyList(),
)
