package com.andersenlab.easyfin.products.impl.presentation

internal sealed interface ProductsScreenEffect {
    data object NavigateToCreateAccountScreen : ProductsScreenEffect
    data object NavigateToLoginScreen : ProductsScreenEffect
    data class NavigateToAccountDetailsScreen(val accountNumber: String) : ProductsScreenEffect
}
