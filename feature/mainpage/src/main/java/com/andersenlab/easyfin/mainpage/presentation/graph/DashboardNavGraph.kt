package com.andersenlab.easyfin.mainpage.presentation.graph

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.andersenlab.easyfin.core_navigation.screens.AccountScreens
import com.andersenlab.easyfin.core_navigation.screens.DashboardScreens
import com.andersenlab.easyfin.core_navigation.screens.LogoutScreens
import com.andersenlab.easyfin.core_navigation.screens.ProfileScreens
import com.andersenlab.easyfin.mainpage.presentation.dashboard.DashboardScreen

fun NavGraphBuilder.dashboardNavGraph(navController: NavController) {
    composable<DashboardScreens.Dashboard> {
        DashboardScreen(
            globalNavController = navController,
            navigateToChooseAccountType = { navController.navigate(AccountScreens.ChooseAccountType) },
            navigateToLogoutScreen = { navController.navigate(LogoutScreens.Logout) },
            navigateToAccountStatement = { accountNumber ->
                navController.navigate(AccountScreens.AccountStatement(accountNumber = accountNumber))
            },
            navigateToProfileScreen = { navController.navigate(ProfileScreens.Profile) }

        )
    }
}
