package com.andersenlab.easyfin.products.impl.presentation

import androidx.compose.runtime.Stable
import com.andersenlab.easyfin.account.api.domain.model.Account
import com.andersenlab.easyfin.card.api.domain.model.Card
import com.andersenlab.easyfin.core.domain.model.LoadingState
import kotlin.enums.EnumEntries

@Stable
internal data class ProductsScreenState(
    val accounts: Map<Account, List<Card>> = emptyMap(),
    val selectedTabIndex: Int = 0,
    val tabs: EnumEntries<ProductsScreenNavTabs> = ProductsScreenNavTabs.entries,
    val loadingState: LoadingState = LoadingState.Loading,
)
