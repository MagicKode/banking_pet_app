package com.andersenlab.easyfin.account.impl.presentation.createaccount.confirmaccountcreation

internal sealed interface ConfirmAccountCreationEffect {
    data object NavigateBack : ConfirmAccountCreationEffect
    data class NavigateToAccountDetails(val accountNumber: String) : ConfirmAccountCreationEffect
    data object NavigateToPrivacyPolicyText : ConfirmAccountCreationEffect
    data object NavigateToMain : ConfirmAccountCreationEffect
}
