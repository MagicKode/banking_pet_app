package com.andersenlab.easyfin.logout.presentation.graph

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.andersenlab.easyfin.core_navigation.screens.LogoutScreens
import com.andersenlab.easyfin.core_navigation.screens.WelcomeScreens
import com.andersenlab.easyfin.logout.presentation.LogoutScreen

fun NavGraphBuilder.logoutNavGraph(navController: NavController) {
    composable<LogoutScreens.Logout> {
        LogoutScreen(
            onDecline = { navController.popBackStack() },
            onLogout = { navController.navigate(WelcomeScreens.Welcome) }
        )
    }
}
