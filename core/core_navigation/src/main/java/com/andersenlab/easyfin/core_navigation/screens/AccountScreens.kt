package com.andersenlab.easyfin.core_navigation.screens

import com.andersenlab.easyfin.transaction.api.presentation.getFakeTransactions
import kotlinx.serialization.Serializable

object AccountScreens {
    val transactions = getFakeTransactions()

    @Serializable
    data object ChooseAccountType

    @Serializable
    data object SelectAccountCurrency

    @Serializable
    data object ConfirmAccountCreation

    @Serializable
    data object NewStatement

    @Serializable
    data class AccountStatement(val accountNumber: String)

    @Serializable
    data object AccountFilter

    @Serializable
    data object Search
}
