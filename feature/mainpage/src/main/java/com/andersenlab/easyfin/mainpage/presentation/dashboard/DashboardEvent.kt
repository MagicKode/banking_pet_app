package com.andersenlab.easyfin.mainpage.presentation.dashboard

import com.andersenlab.easyfin.core_navigation.screens.DashboardScreens

internal sealed interface DashboardEvent {
    data class ChangeBottomItem(val newTab: DashboardScreens) : DashboardEvent
    data object NavigateToChooseAccountType : DashboardEvent
    data object NavigateToProfileScreen : DashboardEvent
    data object NavigateToLogoutScreen : DashboardEvent
    data class NavigateToAccountStatement(val accountNumber: String) : DashboardEvent
}
