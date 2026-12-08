package com.andersenlab.easyfin.mainpage.presentation.mainpage.state

internal sealed interface MainPageEffect {
    data object NavigateToProfileScreen : MainPageEffect
    data object NavigateToNotificationScreen : MainPageEffect
    data object NavigateToChatScreen : MainPageEffect
    data object NavigateToLogoutScreen : MainPageEffect
    data object NavigateToCreateAccountScreen : MainPageEffect
    data object NavigateToTemplatesDetailsScreen : MainPageEffect
    data class NavigateToAccountDetailsScreen(val accountNumber: String) : MainPageEffect
}
