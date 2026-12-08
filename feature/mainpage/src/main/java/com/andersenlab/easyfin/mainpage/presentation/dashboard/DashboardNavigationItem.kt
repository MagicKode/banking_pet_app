package com.andersenlab.easyfin.mainpage.presentation.dashboard

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class DashboardNavigationItem<T : Any>(
    @StringRes val titleResId: Int,
    @DrawableRes val iconResId: Int,
    val route: T
)
