package com.andersenlab.easyfin.mainpage.presentation.dashboard

internal sealed interface DashboardEffect {
    data object NavigateToChooseAccountType : DashboardEffect
    data object NavigateToLogoutScreen : DashboardEffect
    data object NavigateToProfileScreen : DashboardEffect
    data class NavigateToAccountStatement(val accountNumber: String) : DashboardEffect
}
