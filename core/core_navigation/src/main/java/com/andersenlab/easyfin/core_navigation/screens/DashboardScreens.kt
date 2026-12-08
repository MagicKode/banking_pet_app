package com.andersenlab.easyfin.core_navigation.screens

import kotlinx.serialization.Serializable

sealed interface DashboardScreens {

    @Serializable
    data object Dashboard : DashboardScreens

    @Serializable
    data object Transactions : DashboardScreens

    @Serializable
    data object Products : DashboardScreens

    @Serializable
    data object MainPage : DashboardScreens

    @Serializable
    data object History : DashboardScreens

    @Serializable
    data object More : DashboardScreens
}
