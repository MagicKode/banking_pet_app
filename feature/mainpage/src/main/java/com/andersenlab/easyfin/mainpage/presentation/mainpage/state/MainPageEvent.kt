package com.andersenlab.easyfin.mainpage.presentation.mainpage.state

internal sealed interface MainPageEvent {
    data object OnLoadAccounts : MainPageEvent
    data object OnLoadTemplates : MainPageEvent

//    data object OnLoadExchangeRates : MainPageEvent
    data object OnLoadLastTransaction : MainPageEvent
    data object OnNotificationClick : MainPageEvent
    data object OnChatClick : MainPageEvent
    data object OnProfileClick : MainPageEvent
    data object OnCreateAccountClick : MainPageEvent
    data object OnSeeAllTemplatesClick : MainPageEvent
    data class OnAccountClick(val accountNumber: String) : MainPageEvent
    data object OnDismissErrorDialog : MainPageEvent
}
