package com.andersenlab.easyfin.mainpage.presentation.dashboard

import com.andersenlab.easyfin.core_navigation.screens.DashboardScreens
import com.andersenlab.easyfin.mainpage.R

internal object DashboardMenuItems {

    val menuItems = listOf(
        DashboardNavigationItem(
            titleResId = R.string.transactions,
            iconResId = com.andersenlab.easyfin.uikit.R.drawable.sync_alt,
            route = DashboardScreens.Transactions
        ),
        DashboardNavigationItem(
            titleResId = R.string.products,
            iconResId = com.andersenlab.easyfin.uikit.R.drawable.view_object_track,
            route = DashboardScreens.Products
        ),
        DashboardNavigationItem(
            titleResId = R.string.main,
            iconResId = com.andersenlab.easyfin.uikit.R.drawable.home,
            route = DashboardScreens.MainPage
        ),
        DashboardNavigationItem(
            titleResId = R.string.history,
            iconResId = com.andersenlab.easyfin.uikit.R.drawable.history_light,
            route = DashboardScreens.History
        ),
        DashboardNavigationItem(
            titleResId = R.string.more,
            iconResId = com.andersenlab.easyfin.uikit.R.drawable.more_horiz,
            route = DashboardScreens.More
        ),
    )
}
