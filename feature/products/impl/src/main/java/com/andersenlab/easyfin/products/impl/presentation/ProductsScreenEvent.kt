package com.andersenlab.easyfin.products.impl.presentation

internal sealed interface ProductsScreenEvent {
    data object OnCreateAccountClick : ProductsScreenEvent
    data class OnAccountCardClick(val accountNumber: String) : ProductsScreenEvent
    data class OnProductsNavTabClick(val index: Int) : ProductsScreenEvent
    data object OnLoadAccounts : ProductsScreenEvent
    data object OnDismissErrorDialog : ProductsScreenEvent
}
