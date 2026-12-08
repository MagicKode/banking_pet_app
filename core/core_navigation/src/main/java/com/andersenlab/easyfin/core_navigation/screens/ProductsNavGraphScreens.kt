package com.andersenlab.easyfin.core_navigation.screens

import kotlinx.serialization.Serializable

sealed interface ProductsNavGraphScreens {

    @Serializable
    data object Products : ProductsNavGraphScreens

    @Serializable
    data class AccountDetails(val accountNumber: String) : ProductsNavGraphScreens
}
