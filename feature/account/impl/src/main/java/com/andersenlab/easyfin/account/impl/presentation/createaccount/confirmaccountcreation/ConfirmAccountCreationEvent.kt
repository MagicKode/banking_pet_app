package com.andersenlab.easyfin.account.impl.presentation.createaccount.confirmaccountcreation

internal sealed interface ConfirmAccountCreationEvent {
    data object OnNavigateBackButton : ConfirmAccountCreationEvent
    data object OnSuccessNotificationDialogClick : ConfirmAccountCreationEvent
    data object OnAcceptPrivacyPolicyCheckboxClick : ConfirmAccountCreationEvent
    data object OnPrivacyPolicyTextClick : ConfirmAccountCreationEvent
    data object OnDismissErrorDialog : ConfirmAccountCreationEvent
    data object OnContinueButtonClick : ConfirmAccountCreationEvent
}
